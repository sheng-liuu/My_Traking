package com.ifco.traking.domain.model;

import java.time.Instant;

public record Telemetry(Long deviceId,
                        Integer measurement,
                        Instant date) {
}
