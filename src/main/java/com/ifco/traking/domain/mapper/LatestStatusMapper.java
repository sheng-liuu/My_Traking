package com.ifco.traking.domain.mapper;

import com.ifco.traking.infrastructure.adapters.input.rest.response.LatestStatusQuery;
import com.ifco.traking.infrastructure.adapters.output.entity.LatestStatusEntity;

public class LatestStatusMapper {

    public static LatestStatusQuery toDTO(LatestStatusEntity status) {
        return new LatestStatusQuery(
                status.getDeviceId(),
                status.getMeasurement(),
                status.getDate()
        );
    }
}

