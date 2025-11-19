package com.ifco.traking.application.ports.output;

import com.ifco.traking.domain.model.Telemetry;
import com.ifco.traking.infrastructure.adapters.output.entity.LatestStatusEntity;

import java.util.List;

public interface LatestStatusPort {

    void updateLatestStatus(Telemetry telemetry);

    List<LatestStatusEntity> listLatestStatus();
}
