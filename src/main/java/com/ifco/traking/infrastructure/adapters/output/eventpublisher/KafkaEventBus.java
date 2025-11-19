package com.ifco.traking.infrastructure.adapters.output.eventpublisher;

import com.ifco.traking.infrastructure.adapters.input.eventlistener.event.TelemetryRecordedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class KafkaEventBus {
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishTelemetryRecorded(TelemetryRecordedEvent telemetryRecorded) {
        kafkaTemplate.send("telemetry-recorded", telemetryRecorded);
    }
}
