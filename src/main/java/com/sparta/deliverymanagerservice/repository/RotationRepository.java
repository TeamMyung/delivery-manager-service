package com.sparta.deliverymanagerservice.repository;

import com.sparta.deliverymanagerservice.domain.DeliveryType;
import com.sparta.deliverymanagerservice.domain.Rotation;
import com.sparta.deliverymanagerservice.domain.RotationId;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface RotationRepository extends JpaRepository<Rotation, RotationId> {

    // 그룹별 포인터 한 줄만 SELECT ... FOR UPDATE (동시성 제어)
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
              select r from Rotation r
              where r.deliveryType = :type
                and r.hubId = :hubId
            """)
    Optional<Rotation> lockByGroup(@Param("type") DeliveryType type,
                                   @Param("hubId") UUID hubId);


}
