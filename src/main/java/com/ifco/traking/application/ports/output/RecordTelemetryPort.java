package com.ifco.traking.application.ports.output;

import com.ifco.traking.domain.model.Telemetry;

public interface RecordTelemetryPort {

    void saveTelemetry(Telemetry telemetry);
}
