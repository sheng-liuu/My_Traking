package com.ifco.traking.application.ports.input;

import com.ifco.traking.domain.model.Telemetry;

public interface RecordTelemetryCommandHandler {

    void recordTelemetry(Telemetry telemetry);

}
