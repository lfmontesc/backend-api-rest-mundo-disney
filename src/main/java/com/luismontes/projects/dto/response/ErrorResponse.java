package com.luismontes.projects.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponse(
        @JsonProperty("http_code")
        int httpCode,
        String url,
        @JsonProperty("http_method")
        String httpMethod,
        String message,
        @JsonProperty("backend_message")
        String backendMessage,
        LocalDateTime timestamp,
        List<String> details) {

}
