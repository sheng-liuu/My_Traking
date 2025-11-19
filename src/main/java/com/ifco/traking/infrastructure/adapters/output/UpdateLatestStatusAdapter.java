package com.ifco.traking.infrastructure.adapters.output;

import com.ifco.traking.application.ports.output.LatestStatusPort;
import com.ifco.traking.domain.model.Telemetry;
import com.ifco.traking.infrastructure.adapters.output.entity.LatestStatusEntity;
import com.ifco.traking.infrastructure.adapters.output.repository.LatestStatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class UpdateLatestStatusAdapter implements LatestStatusPort {
    private final LatestStatusRepository latestStatusRepository;

    @Override
    public void updateLatestStatus(Telemetry telemetry) {
        latestStatusRepository.updateLatest(telemetry.deviceId(), telemetry.measurement(), telemetry.date());
    }

    @Override
    public List<LatestStatusEntity> listLatestStatus() {
        return latestStatusRepository.findAll();
    }
}
