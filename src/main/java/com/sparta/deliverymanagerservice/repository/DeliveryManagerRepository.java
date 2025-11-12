package com.sparta.deliverymanagerservice.repository;

import com.sparta.deliverymanagerservice.domain.DeliveryManager;
import com.sparta.deliverymanagerservice.domain.DeliveryType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DeliveryManagerRepository extends JpaRepository<DeliveryManager, Long> {

    // ---- H2H (hubId = null) 전용 ----
    @Query("""
              select coalesce(max(dm.sequence), 0)
              from DeliveryManager dm
              where dm.deliveryType = :deliveryType
                and dm.hubId is null
            """)
    long maxSeqH2H(@Param("deliveryType") DeliveryType deliveryType);

    @Query("""
              select dm from DeliveryManager dm
              where dm.deliveryType = :deliveryType
                and dm.hubId is null
              order by dm.sequence asc
            """)
    Page<DeliveryManager> findFirstH2H(@Param("deliveryType") DeliveryType deliveryType, Pageable pageable);

    @Query("""
              select dm from DeliveryManager dm
              where dm.deliveryType = :deliveryType
                and dm.hubId is null
                and dm.sequence > :sequence
              order by dm.sequence asc
            """)
    List<DeliveryManager> findNextAfterH2H(@Param("deliveryType") DeliveryType deliveryType, @Param("sequence") long sequence);

    @Query("""
              select dm from DeliveryManager dm
              where dm.deliveryType = :deliveryType
                and dm.hubId is null
                and dm.sequence = :sequence
            """)
    Optional<DeliveryManager> findBySeqH2H(@Param("deliveryType") DeliveryType deliveryType, @Param("sequence") long sequence);

    // ---- H2V (hubId != null) 전용 ----
    @Query("""
              select coalesce(max(dm.sequence), 0)
              from DeliveryManager dm
              where dm.deliveryType = :deliveryType
                and dm.hubId = :hubId
            """)
    long maxSeqH2V(@Param("deliveryType") DeliveryType deliveryType, @Param("hubId") UUID hubId);

    @Query("""
              select dm from DeliveryManager dm
              where dm.deliveryType = :deliveryType
                and dm.hubId = :hubId
              order by dm.sequence asc
            """)
    Page<DeliveryManager> findFirstH2V(@Param("deliveryType") DeliveryType deliveryType, @Param("hubId") UUID hubId, Pageable pageable);

    @Query("""
              select dm from DeliveryManager dm
              where dm.deliveryType = :deliveryType
                and dm.hubId = :hubId
                and dm.sequence > :sequence
              order by dm.sequence asc
            """)
    List<DeliveryManager> findNextAfterH2V(@Param("deliveryType") DeliveryType deliveryType, @Param("hubId") UUID hubId, @Param("sequence") long sequence);

    @Query("""
              select dm from DeliveryManager dm
              where dm.deliveryType = :deliveryType
                and dm.hubId = :hubId
                and dm.sequence = :sequence
            """)
    Optional<DeliveryManager> findBySeqH2V(@Param("deliveryType") DeliveryType deliveryType, @Param("hubId") UUID hubId, @Param("sequence") long sequence);
}
