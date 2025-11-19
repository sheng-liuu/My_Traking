package com.ifco.traking.infrastructure.adapters.input.rest.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LatestStatusQuery {
    private Long deviceId;

    private Integer measurement;

    private Instant date;
}
