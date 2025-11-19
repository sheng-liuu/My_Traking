package com.ifco.traking.infrastructure.adapters.output.repository;

import com.ifco.traking.infrastructure.adapters.output.entity.TelemetryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TelemetryRepository extends JpaRepository<TelemetryEntity, Long> {
}
