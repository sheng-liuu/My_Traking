package com.ifco.traking.infrastructure.adapters.input.eventlistener.event;

import java.time.Instant;

public record TelemetryRecordedEvent(
        Long deviceId,
        Integer measurement,
        Instant date
) {}
