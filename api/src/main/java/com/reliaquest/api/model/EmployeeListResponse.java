package com.reliaquest.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.Data;

@Data
public class EmployeeListResponse {

    @JsonProperty("status")
    private String status;

    @JsonProperty("data")
    private List<Employee> data;
}
