package com.ifco.traking.infrastructure.adapters.input.eventlistener;

import com.ifco.traking.infrastructure.adapters.input.eventlistener.event.TelemetryRecordedEvent;
import com.ifco.traking.infrastructure.adapters.output.repository.LatestStatusRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class KafkaTelemetryRecordedListener {
    private final LatestStatusRepository latestStatusRepository;

    @KafkaListener(topics = "telemetry-recorded", groupId = "telemetry-group")
    public void handle(TelemetryRecordedEvent event) {
        latestStatusRepository.updateLatest(event.deviceId(),
                event.measurement(),
                event.date());
        log.info("Telemetry recorded with id " + event.deviceId() + " at " + event.date());
    }
}
