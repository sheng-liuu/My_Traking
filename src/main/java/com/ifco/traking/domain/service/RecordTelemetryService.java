package com.ifco.traking.domain.service;

import com.ifco.traking.application.ports.input.RecordTelemetryCommandHandler;
import com.ifco.traking.application.ports.output.RecordTelemetryPort;
import com.ifco.traking.infrastructure.adapters.input.eventlistener.event.TelemetryRecordedEvent;
import com.ifco.traking.domain.model.Telemetry;
import com.ifco.traking.infrastructure.adapters.output.eventpublisher.KafkaEventBus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RecordTelemetryService implements RecordTelemetryCommandHandler {
    private final RecordTelemetryPort recordTelemetryPort;
    private final KafkaEventBus eventBus;

    public void recordTelemetry(Telemetry telemetry) {
        recordTelemetryPort.saveTelemetry(telemetry);

        TelemetryRecordedEvent event = new TelemetryRecordedEvent(
                telemetry.deviceId(),
                telemetry.measurement(),
                telemetry.date()
        );

        eventBus.publishTelemetryRecorded(event);
    }
}
