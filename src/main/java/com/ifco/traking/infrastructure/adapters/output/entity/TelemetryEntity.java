package com.ifco.traking.infrastructure.adapters.output.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "telemetry")
public class TelemetryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long deviceId;

    private Integer measurement;

    private Instant date;

    public TelemetryEntity(Long deviceId, Integer measurement, Instant date) {
        this.deviceId = deviceId;
        this.measurement = measurement;
        this.date = date;
    }
}

