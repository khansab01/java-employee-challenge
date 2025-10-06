package com.reliaquest.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class EmployeeResponse {

    @JsonProperty("status")
    private String status;

    @JsonProperty("data")
    private Employee data;
}
