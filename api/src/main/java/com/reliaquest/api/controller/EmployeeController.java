package com.reliaquest.api.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.reliaquest.api.constants.EmployeeConstants;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.EmployeeRequest;
import com.reliaquest.api.service.IEmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EmployeeConstants.ApiPaths.BASE_PATH)
@RequiredArgsConstructor
public class EmployeeController {

    private final IEmployeeService employeeService;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = EmployeeConstants.SUMMARY.GET_ALL_EMPLOYEES,
            description = EmployeeConstants.DESCRIPTION.GET_ALL_EMPLOYEES)
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = EmployeeConstants.ApiResponseCodes.HTTP_OK,
                        description = EmployeeConstants.DESCRIPTION.GET_ALL_EMPLOYEES),
                @ApiResponse(
                        responseCode = EmployeeConstants.ApiResponseCodes.HTTP_INTERNAL_SERVER_ERROR,
                        description = EmployeeConstants.ApiResponseMessages.SYSTEM_ERROR)
            })
    public ResponseEntity<List<Employee>> getAllEmployees() throws JsonProcessingException {
        return new ResponseEntity<>(employeeService.getAllEmployees(), HttpStatus.OK);
    }

    @GetMapping(path = EmployeeConstants.ApiPaths.SEARCH_EMPLOYEES_BY_NAME, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = EmployeeConstants.SUMMARY.SEARCH_EMPLOYEES_BY_NAME,
            description = EmployeeConstants.DESCRIPTION.SEARCH_EMPLOYEES_BY_NAME)
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = EmployeeConstants.ApiResponseCodes.HTTP_OK,
                        description = EmployeeConstants.DESCRIPTION.SEARCH_EMPLOYEES_BY_NAME),
                @ApiResponse(
                        responseCode = EmployeeConstants.ApiResponseCodes.HTTP_INTERNAL_SERVER_ERROR,
                        description = EmployeeConstants.ApiResponseMessages.SYSTEM_ERROR)
            })
    public ResponseEntity<List<Employee>> getEmployeesByNameSearch(@PathVariable("name") String name)
            throws JsonProcessingException {
        return new ResponseEntity<>(employeeService.getEmployeesByNameSearch(name), HttpStatus.OK);
    }

    @GetMapping(path = EmployeeConstants.ApiPaths.GET_EMPLOYEE_BY_ID, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = EmployeeConstants.SUMMARY.GET_EMPLOYEE_BY_ID,
            description = EmployeeConstants.DESCRIPTION.GET_EMPLOYEE_BY_ID)
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = EmployeeConstants.ApiResponseCodes.HTTP_OK,
                        description = EmployeeConstants.DESCRIPTION.GET_EMPLOYEE_BY_ID),
                @ApiResponse(
                        responseCode = EmployeeConstants.ApiResponseCodes.HTTP_INTERNAL_SERVER_ERROR,
                        description = EmployeeConstants.ApiResponseMessages.SYSTEM_ERROR)
            })
    public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") String id) throws JsonProcessingException {
        return new ResponseEntity<>(employeeService.getEmployeeById(id), HttpStatus.OK);
    }

    @GetMapping(path = EmployeeConstants.ApiPaths.GET_HIGHEST_SALARY, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = EmployeeConstants.SUMMARY.GET_HIGHEST_SALARY,
            description = EmployeeConstants.DESCRIPTION.GET_HIGHEST_SALARY)
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = EmployeeConstants.ApiResponseCodes.HTTP_OK,
                        description = EmployeeConstants.DESCRIPTION.GET_HIGHEST_SALARY),
                @ApiResponse(
                        responseCode = EmployeeConstants.ApiResponseCodes.HTTP_INTERNAL_SERVER_ERROR,
                        description = EmployeeConstants.ApiResponseMessages.SYSTEM_ERROR)
            })
    public ResponseEntity<Integer> getHighestSalaryOfEmployees() throws JsonProcessingException {
        return new ResponseEntity<>(employeeService.getHighestSalaryOfEmployees(), HttpStatus.OK);
    }

    @GetMapping(path = EmployeeConstants.ApiPaths.TOP_TEN, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = EmployeeConstants.SUMMARY.TOP_TEN, description = EmployeeConstants.DESCRIPTION.TOP_TEN)
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = EmployeeConstants.ApiResponseCodes.HTTP_OK,
                        description = EmployeeConstants.DESCRIPTION.TOP_TEN),
                @ApiResponse(
                        responseCode = EmployeeConstants.ApiResponseCodes.HTTP_INTERNAL_SERVER_ERROR,
                        description = EmployeeConstants.ApiResponseMessages.SYSTEM_ERROR)
            })
    public ResponseEntity<List<Employee>> getTop10HighestEarningEmployeeNames() throws JsonProcessingException {
        return new ResponseEntity<>(employeeService.getTop10HighestEarningEmployeeNames(), HttpStatus.OK);
    }

    @PostMapping
    @Operation(
            summary = EmployeeConstants.SUMMARY.CREATE_EMPLOYEE,
            description = EmployeeConstants.DESCRIPTION.CREATE_EMPLOYEE)
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = EmployeeConstants.ApiResponseCodes.HTTP_OK,
                        description = EmployeeConstants.DESCRIPTION.CREATE_EMPLOYEE),
                @ApiResponse(
                        responseCode = EmployeeConstants.ApiResponseCodes.HTTP_INTERNAL_SERVER_ERROR,
                        description = EmployeeConstants.ApiResponseMessages.SYSTEM_ERROR)
            })
    public ResponseEntity<Employee> createEmployee(@RequestBody EmployeeRequest employeeInput) {
        return new ResponseEntity<>(employeeService.createEmployee(employeeInput), HttpStatus.OK);
    }

    @DeleteMapping(path = EmployeeConstants.ApiPaths.DELETE_EMPLOYEE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = EmployeeConstants.SUMMARY.DELETE_EMPLOYEE,
            description = EmployeeConstants.DESCRIPTION.DELETE_EMPLOYEE)
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = EmployeeConstants.ApiResponseCodes.HTTP_OK,
                        description = EmployeeConstants.DESCRIPTION.DELETE_EMPLOYEE),
                @ApiResponse(
                        responseCode = EmployeeConstants.ApiResponseCodes.HTTP_INTERNAL_SERVER_ERROR,
                        description = EmployeeConstants.ApiResponseMessages.SYSTEM_ERROR)
            })
    public ResponseEntity<String> deleteEmployeeById(@PathVariable String id) {
        return new ResponseEntity<>(employeeService.deleteEmployeeById(id), HttpStatus.OK);
    }
}
