package com.ifco.traking.infrastructure.adapters.output;

import com.ifco.traking.application.ports.output.RecordTelemetryPort;
import com.ifco.traking.domain.model.Telemetry;
import com.ifco.traking.infrastructure.adapters.output.entity.TelemetryEntity;
import com.ifco.traking.infrastructure.adapters.output.repository.TelemetryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class RecordTelemetryAdapter implements RecordTelemetryPort {

    private final TelemetryRepository telemetryRepository;

    public void saveTelemetry(Telemetry telemetry) {
        telemetryRepository.save(new TelemetryEntity(telemetry.deviceId(), telemetry.measurement(),telemetry.date()));
    }
}
