package com.reliaquest.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class DeleteEmployeeResponse {

    @JsonProperty("status")
    private String status;

    @JsonProperty("message")
    private String message;
}
