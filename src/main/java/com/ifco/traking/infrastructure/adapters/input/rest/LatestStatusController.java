package com.ifco.traking.infrastructure.adapters.input.rest;

import com.ifco.traking.application.ports.input.ListLatestStatusQueryHandler;
import com.ifco.traking.infrastructure.adapters.input.rest.response.LatestStatusQuery;
import com.ifco.traking.infrastructure.adapters.input.rest.response.ResponseHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/v1/devices")
@RequiredArgsConstructor
public class LatestStatusController {

    private final ListLatestStatusQueryHandler listLatestStatusQueryHandler;

    @GetMapping("/latest")
    public ResponseEntity<Map<String, Object>> getLatest() {
        List<LatestStatusQuery> latestStatusDTOList = listLatestStatusQueryHandler.listLatestStatus();
        return ResponseHandler.generateResponse("list all the devices with the latest temperature registered successfully", HttpStatus.OK, latestStatusDTOList);
    }
}
