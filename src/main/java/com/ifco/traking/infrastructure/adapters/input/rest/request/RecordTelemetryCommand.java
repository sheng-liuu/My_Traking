package com.ifco.traking.infrastructure.adapters.input.rest.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RecordTelemetryCommand {

    @NotNull(message = "The device id must not be null")
    private Long deviceId;

    @NotNull(message = "The measurement must not be null")
    private Integer measurement;

    @NotNull(message = "The date must not be null")
    @PastOrPresent(message = "Telemetry date cannot be in the future")
    private Instant date;
}
