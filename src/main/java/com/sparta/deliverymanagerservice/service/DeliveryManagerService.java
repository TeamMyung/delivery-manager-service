package com.sparta.deliverymanagerservice.service;

import com.sparta.deliverymanagerservice.domain.DeliveryManager;
import com.sparta.deliverymanagerservice.domain.DeliveryType;
import com.sparta.deliverymanagerservice.dto.request.CreateDeliveryManagerReqDto;
import com.sparta.deliverymanagerservice.global.exception.DeliveryManagerException;
import com.sparta.deliverymanagerservice.repository.DeliveryManagerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static com.sparta.deliverymanagerservice.domain.DeliveryType.HUB_TO_HUB;
import static com.sparta.deliverymanagerservice.global.response.ErrorCode.DELIVERY_MANAGER_HUB_ID_REQUIRED;

@Service
@RequiredArgsConstructor
public class DeliveryManagerService {

    private final DeliveryManagerRepository deliveryManagerRepository;

    @Transactional
    public DeliveryManager createDeliveryManager(CreateDeliveryManagerReqDto requestDto) {
        DeliveryType deliveryType = requestDto.getDeliveryType();
        UUID hubId = requestDto.getHubId();
        Long userId = requestDto.getUserId();

        if (deliveryType == HUB_TO_HUB) {
            long nextSeq = deliveryManagerRepository.maxSeqH2H(deliveryType) + 1;
            DeliveryManager deliveryManager = DeliveryManager.builder()
                    .deliveryManagerId(userId)
                    .deliveryType(deliveryType)
                    .hubId(hubId)
                    .sequence(nextSeq)
                    .build();

            return deliveryManagerRepository.save(deliveryManager);
        }

        if (hubId == null) throw new DeliveryManagerException(DELIVERY_MANAGER_HUB_ID_REQUIRED);

        long nextSeq = deliveryManagerRepository.maxSeqH2V(deliveryType, hubId) + 1;
        DeliveryManager deliveryManager = DeliveryManager.builder()
                .deliveryManagerId(userId)
                .deliveryType(deliveryType)
                .hubId(hubId)
                .sequence(nextSeq)
                .build();

        return deliveryManagerRepository.save(deliveryManager);
    }
}
