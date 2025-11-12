package com.sparta.deliverymanagerservice.dto.request;

import com.sparta.deliverymanagerservice.domain.DeliveryType;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
@Builder
public class CreateDeliveryManagerReqDto {

    @NotNull
    private Long userId;

    @NotNull
    private DeliveryType deliveryType;

    private UUID hubId;
}
