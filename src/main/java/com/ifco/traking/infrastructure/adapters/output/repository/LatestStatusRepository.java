package com.ifco.traking.infrastructure.adapters.output.repository;

import com.ifco.traking.infrastructure.adapters.output.entity.LatestStatusEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;

@Repository
public interface LatestStatusRepository extends JpaRepository<LatestStatusEntity, Long> {
    @Modifying
    @Transactional
    @Query(value = """
            INSERT INTO latest_status(device_id, measurement, date)
            VALUES (:deviceId, :measurement, :date)
            ON CONFLICT (device_id)
            DO UPDATE SET 
              measurement = EXCLUDED.measurement,
              date = EXCLUDED.date
            WHERE latest_status.date <= EXCLUDED.date
            """, nativeQuery = true)
    void updateLatest(Long deviceId, Integer measurement, Instant date);
}
