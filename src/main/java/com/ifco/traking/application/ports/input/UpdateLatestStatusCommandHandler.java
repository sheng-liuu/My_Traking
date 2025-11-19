package com.ifco.traking.application.ports.input;

import com.ifco.traking.domain.model.Telemetry;

public interface UpdateLatestStatusCommandHandler {

    void updateLatestTelemetry(Telemetry telemetry);

}
