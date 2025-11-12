package com.sparta.deliverymanagerservice.dto.request;

import com.sparta.deliverymanagerservice.domain.DeliveryType;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class GetCurrentDeliveryManagerIdReqDto {

    @NotNull
    private DeliveryType deliveryType;

    private UUID hubId;
}
