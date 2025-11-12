package com.sparta.deliverymanagerservice.dto.response;

import com.sparta.deliverymanagerservice.domain.DeliveryManager;
import com.sparta.deliverymanagerservice.domain.DeliveryType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateDeliveryManagerResDto {

    private Long deliveryManagerId;
    private DeliveryType deliveryType;
    private UUID hubId;
    private Long sequence;

    public static CreateDeliveryManagerResDto from(DeliveryManager deliveryManager) {
        return CreateDeliveryManagerResDto.builder()
                .deliveryManagerId(deliveryManager.getDeliveryManagerId())
                .deliveryType(deliveryManager.getDeliveryType())
                .hubId(deliveryManager.getHubId())
                .sequence(deliveryManager.getSequence())
                .build();
    }
}
