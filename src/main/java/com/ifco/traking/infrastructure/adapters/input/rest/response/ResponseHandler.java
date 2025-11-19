package com.ifco.traking.infrastructure.adapters.input.rest.response;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;

public class ResponseHandler {
    public static final String MESSAGE = "message";

    public static final String STATUS = "status";

    public static final String CODE = "code";

    public static final String DATA = "data";



    public static ResponseEntity<Map<String, Object>> generateResponse(String message, HttpStatus status) {
        Map<String, Object> map = new HashMap<>();
        map.put(MESSAGE, message);
        map.put(STATUS, status);
        map.put(CODE, status.value());

        return new ResponseEntity<>(map, status);
    }

    public static ResponseEntity<Map<String, Object>> generateResponse(String message, HttpStatus status, Object responseObject) {
        Map<String, Object> map = new HashMap<>();
        map.put(MESSAGE, message);
        map.put(STATUS, status);
        map.put(CODE, status.value());
        map.put(DATA, responseObject);

        return new ResponseEntity<>(map, status);
    }
}
