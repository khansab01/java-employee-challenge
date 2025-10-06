package com.reliaquest.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CreateEmployeeResponse {

    @JsonProperty("status")
    private String status;

    @JsonProperty("data")
    private CreateEmployeeData data;
}
