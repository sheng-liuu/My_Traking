package com.ifco.traking.infrastructure.adapters.output.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "latest_status")
public class LatestStatusEntity {

    @Id
    private Long deviceId;

    private Integer measurement;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Instant date;

}
