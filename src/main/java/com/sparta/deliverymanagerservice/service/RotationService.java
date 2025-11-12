package com.sparta.deliverymanagerservice.service;

import com.sparta.deliverymanagerservice.domain.DeliveryManager;
import com.sparta.deliverymanagerservice.domain.DeliveryType;
import com.sparta.deliverymanagerservice.domain.HubIds;
import com.sparta.deliverymanagerservice.domain.Rotation;
import com.sparta.deliverymanagerservice.dto.request.GetCurrentDeliveryManagerIdReqDto;
import com.sparta.deliverymanagerservice.dto.request.GetNextDeliveryManagerIdReqDto;
import com.sparta.deliverymanagerservice.dto.response.GetCurrentDeliveryManagerIdResDto;
import com.sparta.deliverymanagerservice.dto.response.GetNextDeliveryManagerIdResDto;
import com.sparta.deliverymanagerservice.global.exception.DeliveryManagerException;
import com.sparta.deliverymanagerservice.repository.DeliveryManagerRepository;
import com.sparta.deliverymanagerservice.repository.RotationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

import static com.sparta.deliverymanagerservice.domain.DeliveryType.HUB_TO_HUB;
import static com.sparta.deliverymanagerservice.global.response.ErrorCode.DELIVERY_MANAGER_INVALID_POINTER;
import static com.sparta.deliverymanagerservice.global.response.ErrorCode.DELIVERY_MANAGER_NOT_FOUND;

@Service
@RequiredArgsConstructor
public class RotationService {

    private final DeliveryManagerRepository deliveryManagerRepository;
    private final RotationRepository rotationRepository;

    @Transactional
    public GetCurrentDeliveryManagerIdResDto getCurrentManagerId(GetCurrentDeliveryManagerIdReqDto requestDto) {
        DeliveryType deliveryType = requestDto.getDeliveryType();
        UUID hubId = (deliveryType == HUB_TO_HUB) ? HubIds.normalize(deliveryType, requestDto.getHubId()) : requestDto.getHubId();

        final UUID targetHubId = hubId;

        Rotation rotation = rotationRepository.lockByGroup(deliveryType, targetHubId)
                .orElseGet(() -> rotationRepository.save(
                        Rotation.builder()
                                .deliveryType(deliveryType)
                                .hubId(targetHubId)
                                .currSeq(null)
                                .build()
                ));

        if (rotation.getCurrSeq() == null) {
            Page<DeliveryManager> first = (deliveryType == HUB_TO_HUB)
                    ? deliveryManagerRepository.findFirstH2H(deliveryType, PageRequest.of(0, 1))
                    : deliveryManagerRepository.findFirstH2V(deliveryType, targetHubId, PageRequest.of(0, 1));

            if (first.isEmpty()) throw new DeliveryManagerException(DELIVERY_MANAGER_NOT_FOUND);
            rotation.assignCurrentSeq(first.getContent().get(0).getSequence());
        }

        long sequence = rotation.getCurrSeq();

        return new GetCurrentDeliveryManagerIdResDto(
                (deliveryType == HUB_TO_HUB)
                        ? deliveryManagerRepository.findBySeqH2H(deliveryType, sequence)
                        .orElseThrow(() -> new DeliveryManagerException(DELIVERY_MANAGER_INVALID_POINTER))
                        .getDeliveryManagerId()
                        : deliveryManagerRepository.findBySeqH2V(deliveryType, targetHubId, sequence)
                        .orElseThrow(() -> new DeliveryManagerException(DELIVERY_MANAGER_INVALID_POINTER))
                        .getDeliveryManagerId()
        );
    }

    @Transactional
    public GetNextDeliveryManagerIdResDto getNextDeliveryManagerId(GetNextDeliveryManagerIdReqDto requestDto) {
        DeliveryType deliveryType = requestDto.getDeliveryType();
        UUID hubId = (deliveryType == HUB_TO_HUB) ? HubIds.normalize(deliveryType, requestDto.getHubId()) : requestDto.getHubId();

        final UUID targetHubId = hubId;

        Rotation rotation = rotationRepository.lockByGroup(deliveryType, targetHubId)
                .orElseGet(() -> rotationRepository.save(
                        Rotation.builder()
                                .deliveryType(deliveryType)
                                .hubId(targetHubId)
                                .currSeq(null)
                                .build()
                ));

        long base = (rotation.getCurrSeq() == null) ? Long.MIN_VALUE : rotation.getCurrSeq();

        DeliveryManager next = (deliveryType == HUB_TO_HUB)
                ? pickNextH2H(deliveryType, base)
                : pickNextH2V(deliveryType, targetHubId, base);

        rotation.assignCurrentSeq(next.getSequence());

        return new GetNextDeliveryManagerIdResDto(next.getDeliveryManagerId());
    }

    // ============================ 유틸 메서드 ============================

    private DeliveryManager pickNextH2H(DeliveryType deliveryType, long base) {
        List<DeliveryManager> nextList = deliveryManagerRepository.findNextAfterH2H(deliveryType, base);
        if (!nextList.isEmpty()) return nextList.get(0);

        Page<DeliveryManager> first = deliveryManagerRepository.findFirstH2H(deliveryType, PageRequest.of(0, 1));
        if (first.isEmpty()) throw new DeliveryManagerException(DELIVERY_MANAGER_NOT_FOUND);
        return first.getContent().get(0);
    }

    private DeliveryManager pickNextH2V(DeliveryType deliveryType, UUID hubId, long base) {
        List<DeliveryManager> nextList = deliveryManagerRepository.findNextAfterH2V(deliveryType, hubId, base);
        if (!nextList.isEmpty()) return nextList.get(0);

        Page<DeliveryManager> first = deliveryManagerRepository.findFirstH2V(deliveryType, hubId, PageRequest.of(0, 1));
        if (first.isEmpty()) throw new DeliveryManagerException(DELIVERY_MANAGER_NOT_FOUND);
        return first.getContent().get(0);
    }
}
