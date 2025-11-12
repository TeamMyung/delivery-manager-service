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
public class GetDeliveryManagerResDto {

    private Long deliveryManagerId;
    private DeliveryType type;
    private UUID hubId;

    public static GetDeliveryManagerResDto from(DeliveryManager deliveryManager) {
        return GetDeliveryManagerResDto.builder()
                .deliveryManagerId(deliveryManager.getDeliveryManagerId())
                .type(deliveryManager.getDeliveryType())
                .hubId(deliveryManager.getHubId())
                .build();
    }

    public static GetDeliveryManagerResDto empty() {
        return new GetDeliveryManagerResDto();
    }
}
