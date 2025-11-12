package com.sparta.deliverymanagerservice.domain;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@Entity
@Table(name = "p_delivery_managers")
public class DeliveryManager extends BaseEntity {

    @Id
    private Long deliveryManagerId; // == userId

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DeliveryType deliveryType;

    private UUID hubId;

    public void assignHubId(UUID hubId) {
        this.hubId = hubId;
    }

    private Long sequence;
}
