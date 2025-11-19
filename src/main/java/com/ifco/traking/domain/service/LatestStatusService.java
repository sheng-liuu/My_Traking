package com.ifco.traking.domain.service;

import com.ifco.traking.application.ports.input.ListLatestStatusQueryHandler;
import com.ifco.traking.application.ports.input.UpdateLatestStatusCommandHandler;
import com.ifco.traking.application.ports.output.LatestStatusPort;
import com.ifco.traking.domain.mapper.LatestStatusMapper;
import com.ifco.traking.domain.model.Telemetry;
import com.ifco.traking.infrastructure.adapters.input.rest.response.LatestStatusQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LatestStatusService implements UpdateLatestStatusCommandHandler, ListLatestStatusQueryHandler {
    private final LatestStatusPort latestStatusPort;

    @Override
    public void updateLatestTelemetry(Telemetry telemetry) {
        latestStatusPort.updateLatestStatus(telemetry);
    }

    @Override
    public List<LatestStatusQuery> listLatestStatus() {
        return latestStatusPort.listLatestStatus().stream()
                .map(LatestStatusMapper::toDTO)
                .toList();
    }
}
