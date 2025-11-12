package com.sparta.deliverymanagerservice.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@IdClass(RotationId.class)
@Table(name = "p_delivery_rotations")
public class Rotation {

    @Id
    @Enumerated(EnumType.STRING)
    private DeliveryType deliveryType;

    @Id
    private UUID hubId; // H2H는 null 허용

    private Long currSeq;

    public void assignCurrentSeq(Long currentSeq) {
        this.currSeq = currentSeq;
    }
}
