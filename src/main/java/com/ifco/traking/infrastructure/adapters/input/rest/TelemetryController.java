package com.ifco.traking.infrastructure.adapters.input.rest;

import com.ifco.traking.application.ports.input.RecordTelemetryCommandHandler;
import com.ifco.traking.domain.model.Telemetry;
import com.ifco.traking.infrastructure.adapters.input.rest.request.RecordTelemetryCommand;
import com.ifco.traking.infrastructure.adapters.input.rest.response.ResponseHandler;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("api/v1/telemetry")
@RequiredArgsConstructor
public class TelemetryController {

    private final RecordTelemetryCommandHandler recordTelemetryCommandHandler;

    @PostMapping
    public ResponseEntity<Map<String, Object>> record(@RequestBody @Valid RecordTelemetryCommand recordTelemetryCommand) {
        recordTelemetryCommandHandler.recordTelemetry(new Telemetry(recordTelemetryCommand.getDeviceId(), recordTelemetryCommand.getMeasurement(), recordTelemetryCommand.getDate()));
        return ResponseHandler.generateResponse("Telemetry recorded successfully", HttpStatus.CREATED);
    }
}