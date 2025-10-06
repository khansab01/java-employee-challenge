package com.reliaquest.api.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.reliaquest.api.model.CreateEmployeeData;
import com.reliaquest.api.model.CreateEmployeeResponse;
import com.reliaquest.api.model.DeleteEmployeeResponse;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.EmployeeListResponse;
import com.reliaquest.api.model.EmployeeRequest;
import com.reliaquest.api.model.EmployeeResponse;
import com.reliaquest.api.service.IEmployeeService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Service
public class EmployeeServiceImpl implements IEmployeeService {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${employee.api.base-url}")
    private String baseUrl;

    @Override
    public List<Employee> getAllEmployees() throws JsonProcessingException {
        log.info("Getting all employees");
        try {

            ResponseEntity<EmployeeListResponse> response =
                    restTemplate.exchange(baseUrl, HttpMethod.GET, null, EmployeeListResponse.class);

            if (response.getBody() != null && response.getBody().getData() != null) {
                return convertToEmployeeList(response.getBody().getData());
            }

            return new ArrayList<>();

        } catch (Exception e) {
            log.error("Error getting all employees: " + e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    @Override
    public List<Employee> getEmployeesByNameSearch(String nameFragment) throws JsonProcessingException {
        log.info("Searching employees by name: {}", nameFragment);

        List<Employee> allEmployees = getAllEmployees();

        if (nameFragment == null || nameFragment.trim().isEmpty()) {
            return new ArrayList<>();
        }

        String searchLower = nameFragment.toLowerCase().trim();
        List<Employee> result = new ArrayList<>();

        for (Employee emp : allEmployees) {
            if (emp.getName() != null && emp.getName().toLowerCase().contains(searchLower)) {
                result.add(emp);
            }
        }

        log.info("Found {} employees matching '{}'", result.size(), nameFragment);
        return result;
    }

    @Override
    public Employee getEmployeeById(String id) throws JsonProcessingException {
        log.info("Getting employee by ID: {}", id);

        try {
            String url = baseUrl + "/employee/" + id;

            ResponseEntity<EmployeeResponse> response =
                    restTemplate.exchange(url, HttpMethod.GET, null, EmployeeResponse.class);

            if (response.getBody() != null && response.getBody().getData() != null) {
                return convertToEmployee(response.getBody().getData());
            }

            return null;

        } catch (Exception e) {
            log.error("Error getting employee by ID {}: {}", id, e.getMessage(), e);
            return null;
        }
    }

    @Override
    public int getHighestSalaryOfEmployees() throws JsonProcessingException {
        log.info("Getting highest salary");

        List<Employee> employees = getAllEmployees();

        if (employees.isEmpty()) {
            return 0;
        }

        int maxSalary = 0;
        for (Employee emp : employees) {
            if (emp.getSalary() != null && emp.getSalary() > maxSalary) {
                maxSalary = emp.getSalary();
            }
        }

        log.info("Highest salary: {}", maxSalary);
        return maxSalary;
    }

    @Override
    public List<Employee> getTop10HighestEarningEmployeeNames() throws JsonProcessingException {
        log.info("Getting top 10 highest earning employees");

        List<Employee> employees = getAllEmployees();

        if (employees.isEmpty()) {
            return new ArrayList<>();
        }

        // Sort by salary descending
        employees.sort((e1, e2) -> {
            Integer salary1 = e1.getSalary() != null ? e1.getSalary() : 0;
            Integer salary2 = e2.getSalary() != null ? e2.getSalary() : 0;
            return salary2.compareTo(salary1);
        });

        // Get top 10
        int count = Math.min(10, employees.size());
        List<Employee> top10 = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            top10.add(employees.get(i));
        }

        log.info("Returning top {} highest earners", top10.size());
        return top10;
    }

    @Override
    public Employee createEmployee(EmployeeRequest employeeRequest) {
        log.info("Creating employee: {}", employeeRequest.getName());

        try {
            String url = baseUrl + "/create";

            // Create request body
            Map<String, Object> body = new HashMap<>();
            body.put("name", employeeRequest.getName());
            body.put("salary", String.valueOf(employeeRequest.getSalary()));
            body.put("age", String.valueOf(employeeRequest.getAge()));

            // Set headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

            // Call API
            ResponseEntity<CreateEmployeeResponse> response =
                    restTemplate.exchange(url, HttpMethod.POST, request, CreateEmployeeResponse.class);

            if (response.getBody() != null
                    && "success".equalsIgnoreCase(response.getBody().getStatus())
                    && response.getBody().getData() != null) {

                // Convert to Employee
                CreateEmployeeData data = response.getBody().getData();
                Employee employee = new Employee();
                employee.setId(String.valueOf(data.getId()));
                employee.setName(data.getName());
                employee.setSalary(Integer.parseInt(data.getSalary()));
                employee.setAge(Integer.parseInt(data.getAge()));

                log.info("Employee created successfully with ID: {}", employee.getId());
                return employee;
            }

            log.warn("Employee creation failed");
            return null;

        } catch (Exception e) {
            log.error("Error creating employee: {}", e.getMessage(), e);
            return null;
        }
    }

    @Override
    public String deleteEmployeeById(String id) {
        log.info("Deleting employee with ID: {}", id);

        try {
            // First get the employee to retrieve their name
            Employee employee = getEmployeeById(id);

            if (employee == null) {
                log.warn("Employee not found with ID: {}", id);
                return null;
            }

            String employeeName = employee.getName();

            // Now delete the employee
            String url = baseUrl + "/delete/" + id;

            ResponseEntity<DeleteEmployeeResponse> response =
                    restTemplate.exchange(url, HttpMethod.DELETE, null, DeleteEmployeeResponse.class);

            if (response.getBody() != null
                    && "success".equalsIgnoreCase(response.getBody().getStatus())) {

                log.info("Employee deleted successfully: {}", employeeName);
                return employeeName;
            }

            log.warn("Delete operation returned non-success status");
            return null;

        } catch (Exception e) {
            log.error("Error deleting employee {}: {}", id, e.getMessage(), e);
            return null;
        }
    }

    // ==================== HELPER METHODS ====================

    /**
     * Convert external API Employee to internal Employee model
     */
    private Employee convertToEmployee(Employee apiEmployee) {
        Employee employee = new Employee();
        employee.setId(apiEmployee.getId());
        employee.setName(apiEmployee.getName());
        employee.setSalary(apiEmployee.getSalary());
        employee.setAge(apiEmployee.getAge());
        return employee;
    }

    /**
     * Convert list of external API Employees to internal Employee model
     */
    private List<Employee> convertToEmployeeList(List<Employee> apiEmployees) {
        List<Employee> employees = new ArrayList<>();
        for (Employee apiEmp : apiEmployees) {
            employees.add(convertToEmployee(apiEmp));
        }
        return employees;
    }
}
