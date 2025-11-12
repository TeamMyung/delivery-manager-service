package com.sparta.deliverymanagerservice.domain;

import com.sparta.deliverymanagerservice.global.exception.DeliveryManagerException;

import java.util.UUID;

import static com.sparta.deliverymanagerservice.domain.DeliveryType.HUB_TO_HUB;
import static com.sparta.deliverymanagerservice.domain.DeliveryType.HUB_TO_VENDOR;
import static com.sparta.deliverymanagerservice.global.response.ErrorCode.DELIVERY_MANAGER_HUB_ID_REQUIRED;

public final class HubIds {
    public static final UUID NONE = UUID.fromString("00000000-0000-0000-0000-000000000000");

    /**
     * H2H → 센티널, H2V → 반드시 실제 hubId 필요
     */
    public static UUID normalize(DeliveryType type, UUID hubId) {
        if (type == HUB_TO_HUB) return NONE;
        if (type == HUB_TO_VENDOR && hubId == null) {
            throw new DeliveryManagerException(DELIVERY_MANAGER_HUB_ID_REQUIRED);
        }
        return hubId;
    }

    private HubIds() {
    }
}
