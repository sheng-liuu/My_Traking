package com.ifco.traking.application.ports.input;

import com.ifco.traking.infrastructure.adapters.input.rest.response.LatestStatusQuery;

import java.util.List;

public interface ListLatestStatusQueryHandler {

    List<LatestStatusQuery> listLatestStatus();

}
