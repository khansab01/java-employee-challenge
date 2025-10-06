package com.reliaquest.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.reliaquest.api.model.CreateEmployeeData;
import com.reliaquest.api.model.CreateEmployeeResponse;
import com.reliaquest.api.model.DeleteEmployeeResponse;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.EmployeeListResponse;
import com.reliaquest.api.model.EmployeeRequest;
import com.reliaquest.api.model.EmployeeResponse;
import com.reliaquest.api.service.impl.EmployeeServiceImpl;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private String baseUrl = "http://localhost:8112/api/v1/employee";

    private List<Employee> mockApiEmployees;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(employeeService, "baseUrl", baseUrl);

        // Create mock API employees
        mockApiEmployees = new ArrayList<>();

        Employee emp1 = new Employee();
        emp1.setId("1");
        emp1.setName("Tiger Nixon");
        emp1.setSalary(320800);
        emp1.setAge(61);

        Employee emp2 = new Employee();
        emp2.setId("2");
        emp2.setName("Garrett Winters");
        emp2.setSalary(170750);
        emp2.setAge(63);

        Employee emp3 = new Employee();
        emp3.setId("3");
        emp3.setName("Ashton Cox");
        emp3.setSalary(86000);
        emp3.setAge(66);

        mockApiEmployees.add(emp1);
        mockApiEmployees.add(emp2);
        mockApiEmployees.add(emp3);
    }

    // ==================== GET ALL EMPLOYEES TESTS ====================

    @Test
    void testGetAllEmployees_Success() throws JsonProcessingException {
        // Arrange
        EmployeeListResponse mockResponse = new EmployeeListResponse();
        mockResponse.setStatus("success");
        mockResponse.setData(mockApiEmployees);

        when(restTemplate.exchange(anyString(), eq(HttpMethod.GET), isNull(), eq(EmployeeListResponse.class)))
                .thenReturn(new ResponseEntity<>(mockResponse, HttpStatus.OK));

        // Act
        List<Employee> result = employeeService.getAllEmployees();

        // Assert
        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals("Tiger Nixon", result.get(0).getName());
        assertEquals(320800, result.get(0).getSalary());

        verify(restTemplate, times(1))
                .exchange(anyString(), eq(HttpMethod.GET), isNull(), eq(EmployeeListResponse.class));
    }

    @Test
    void testGetAllEmployees_EmptyList() throws JsonProcessingException {
        // Arrange
        EmployeeListResponse mockResponse = new EmployeeListResponse();
        mockResponse.setStatus("success");
        mockResponse.setData(new ArrayList<>());

        when(restTemplate.exchange(anyString(), eq(HttpMethod.GET), isNull(), eq(EmployeeListResponse.class)))
                .thenReturn(new ResponseEntity<>(mockResponse, HttpStatus.OK));

        // Act
        List<Employee> result = employeeService.getAllEmployees();

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void testGetAllEmployees_Exception() throws JsonProcessingException {
        // Arrange
        when(restTemplate.exchange(anyString(), eq(HttpMethod.GET), isNull(), eq(EmployeeListResponse.class)))
                .thenThrow(new RuntimeException("API Error"));

        // Act
        List<Employee> result = employeeService.getAllEmployees();

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    // ==================== SEARCH BY NAME TESTS ====================

    @Test
    void testGetEmployeesByNameSearch_Success() throws JsonProcessingException {
        // Arrange
        EmployeeListResponse mockResponse = new EmployeeListResponse();
        mockResponse.setStatus("success");
        mockResponse.setData(mockApiEmployees);

        when(restTemplate.exchange(anyString(), eq(HttpMethod.GET), isNull(), eq(EmployeeListResponse.class)))
                .thenReturn(new ResponseEntity<>(mockResponse, HttpStatus.OK));

        // Act
        List<Employee> result = employeeService.getEmployeesByNameSearch("Tiger");

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Tiger Nixon", result.get(0).getName());
    }

    @Test
    void testGetEmployeesByNameSearch_CaseInsensitive() throws JsonProcessingException {
        // Arrange
        EmployeeListResponse mockResponse = new EmployeeListResponse();
        mockResponse.setStatus("success");
        mockResponse.setData(mockApiEmployees);

        when(restTemplate.exchange(anyString(), eq(HttpMethod.GET), isNull(), eq(EmployeeListResponse.class)))
                .thenReturn(new ResponseEntity<>(mockResponse, HttpStatus.OK));

        // Act
        List<Employee> result = employeeService.getEmployeesByNameSearch("tiger");

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Tiger Nixon", result.get(0).getName());
    }

    @Test
    void testGetEmployeesByNameSearch_EmptyString() throws JsonProcessingException {
        // Act
        List<Employee> result = employeeService.getEmployeesByNameSearch("");

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(restTemplate, never()).exchange(anyString(), any(), any(), any(Class.class));
    }

    @Test
    void testGetEmployeesByNameSearch_NoMatch() throws JsonProcessingException {
        // Arrange
        EmployeeListResponse mockResponse = new EmployeeListResponse();
        mockResponse.setStatus("success");
        mockResponse.setData(mockApiEmployees);

        when(restTemplate.exchange(anyString(), eq(HttpMethod.GET), isNull(), eq(EmployeeListResponse.class)))
                .thenReturn(new ResponseEntity<>(mockResponse, HttpStatus.OK));

        // Act
        List<Employee> result = employeeService.getEmployeesByNameSearch("NonExistent");

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    // ==================== GET BY ID TESTS ====================

    @Test
    void testGetEmployeeById_Success() throws JsonProcessingException {
        // Arrange
        EmployeeResponse mockResponse = new EmployeeResponse();
        mockResponse.setStatus("success");
        mockResponse.setData(mockApiEmployees.get(0));

        when(restTemplate.exchange(contains("/employee/1"), eq(HttpMethod.GET), isNull(), eq(EmployeeResponse.class)))
                .thenReturn(new ResponseEntity<>(mockResponse, HttpStatus.OK));

        // Act
        Employee result = employeeService.getEmployeeById("1");

        // Assert
        assertNotNull(result);
        assertEquals("1", result.getId());
        assertEquals("Tiger Nixon", result.getName());
        assertEquals(320800, result.getSalary());
    }

    @Test
    void testGetEmployeeById_NotFound() throws JsonProcessingException {
        // Arrange
        when(restTemplate.exchange(contains("/employee/999"), eq(HttpMethod.GET), isNull(), eq(EmployeeResponse.class)))
                .thenThrow(new RuntimeException("Not found"));

        // Act
        Employee result = employeeService.getEmployeeById("999");

        // Assert
        assertNull(result);
    }

    // ==================== HIGHEST SALARY TESTS ====================

    @Test
    void testGetHighestSalaryOfEmployees_Success() throws JsonProcessingException {
        // Arrange
        EmployeeListResponse mockResponse = new EmployeeListResponse();
        mockResponse.setStatus("success");
        mockResponse.setData(mockApiEmployees);

        when(restTemplate.exchange(anyString(), eq(HttpMethod.GET), isNull(), eq(EmployeeListResponse.class)))
                .thenReturn(new ResponseEntity<>(mockResponse, HttpStatus.OK));

        // Act
        int result = employeeService.getHighestSalaryOfEmployees();

        // Assert
        assertEquals(320800, result);
    }

    @Test
    void testGetHighestSalaryOfEmployees_EmptyList() throws JsonProcessingException {
        // Arrange
        EmployeeListResponse mockResponse = new EmployeeListResponse();
        mockResponse.setStatus("success");
        mockResponse.setData(new ArrayList<>());

        when(restTemplate.exchange(anyString(), eq(HttpMethod.GET), isNull(), eq(EmployeeListResponse.class)))
                .thenReturn(new ResponseEntity<>(mockResponse, HttpStatus.OK));

        // Act
        int result = employeeService.getHighestSalaryOfEmployees();

        // Assert
        assertEquals(0, result);
    }

    // ==================== TOP 10 EARNERS TESTS ====================

    @Test
    void testGetTop10HighestEarningEmployeeNames_Success() throws JsonProcessingException {
        // Arrange
        EmployeeListResponse mockResponse = new EmployeeListResponse();
        mockResponse.setStatus("success");
        mockResponse.setData(mockApiEmployees);

        when(restTemplate.exchange(anyString(), eq(HttpMethod.GET), isNull(), eq(EmployeeListResponse.class)))
                .thenReturn(new ResponseEntity<>(mockResponse, HttpStatus.OK));

        // Act
        List<Employee> result = employeeService.getTop10HighestEarningEmployeeNames();

        // Assert
        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals("Tiger Nixon", result.get(0).getName()); // Highest salary first
        assertEquals(320800, result.get(0).getSalary());
    }

    @Test
    void testGetTop10HighestEarningEmployeeNames_MoreThan10() throws JsonProcessingException {
        // Arrange - Create 15 employees
        List<Employee> manyEmployees = new ArrayList<>();
        for (int i = 1; i <= 15; i++) {
            Employee emp = new Employee();
            emp.setId(String.valueOf(i));
            emp.setName("Employee " + i);
            emp.setSalary(50000 + (i * 1000));
            emp.setAge(30);
            manyEmployees.add(emp);
        }

        EmployeeListResponse mockResponse = new EmployeeListResponse();
        mockResponse.setStatus("success");
        mockResponse.setData(manyEmployees);

        when(restTemplate.exchange(anyString(), eq(HttpMethod.GET), isNull(), eq(EmployeeListResponse.class)))
                .thenReturn(new ResponseEntity<>(mockResponse, HttpStatus.OK));

        // Act
        List<Employee> result = employeeService.getTop10HighestEarningEmployeeNames();

        // Assert
        assertNotNull(result);
        assertEquals(10, result.size()); // Should limit to 10
        assertEquals("Employee 15", result.get(0).getName()); // Highest earner
    }

    // ==================== CREATE EMPLOYEE TESTS ====================

    @Test
    void testCreateEmployee_Success() {
        // Arrange
        EmployeeRequest request = new EmployeeRequest();
        request.setName("John Doe");
        request.setSalary(80000);
        request.setAge(30);

        CreateEmployeeData data = new CreateEmployeeData();
        data.setId(100);
        data.setName("John Doe");
        data.setSalary("80000");
        data.setAge("30");

        CreateEmployeeResponse mockResponse = new CreateEmployeeResponse();
        mockResponse.setStatus("success");
        mockResponse.setData(data);

        when(restTemplate.exchange(contains("/create"), eq(HttpMethod.POST), any(), eq(CreateEmployeeResponse.class)))
                .thenReturn(new ResponseEntity<>(mockResponse, HttpStatus.OK));

        // Act
        Employee result = employeeService.createEmployee(request);

        // Assert
        assertNotNull(result);
        assertEquals("100", result.getId());
        assertEquals("John Doe", result.getName());
        assertEquals(80000, result.getSalary());
        assertEquals(30, result.getAge());
    }

    @Test
    void testCreateEmployee_Failure() {
        // Arrange
        EmployeeRequest request = new EmployeeRequest();
        request.setName("John Doe");
        request.setSalary(80000);
        request.setAge(30);

        when(restTemplate.exchange(contains("/create"), eq(HttpMethod.POST), any(), eq(CreateEmployeeResponse.class)))
                .thenThrow(new RuntimeException("API Error"));

        // Act
        Employee result = employeeService.createEmployee(request);

        // Assert
        assertNull(result);
    }

    // ==================== DELETE EMPLOYEE TESTS ====================

    @Test
    void testDeleteEmployeeById_Success() throws JsonProcessingException {
        // Arrange
        EmployeeResponse getResponse = new EmployeeResponse();
        getResponse.setStatus("success");
        getResponse.setData(mockApiEmployees.get(0));

        DeleteEmployeeResponse deleteResponse = new DeleteEmployeeResponse();
        deleteResponse.setStatus("success");
        deleteResponse.setMessage("successfully! deleted Record");

        when(restTemplate.exchange(contains("/employee/1"), eq(HttpMethod.GET), isNull(), eq(EmployeeResponse.class)))
                .thenReturn(new ResponseEntity<>(getResponse, HttpStatus.OK));

        when(restTemplate.exchange(
                        contains("/delete/1"), eq(HttpMethod.DELETE), isNull(), eq(DeleteEmployeeResponse.class)))
                .thenReturn(new ResponseEntity<>(deleteResponse, HttpStatus.OK));

        // Act
        String result = employeeService.deleteEmployeeById("1");

        // Assert
        assertEquals("Tiger Nixon", result);
        verify(restTemplate, times(1))
                .exchange(contains("/employee/1"), eq(HttpMethod.GET), isNull(), eq(EmployeeResponse.class));
        verify(restTemplate, times(1))
                .exchange(contains("/delete/1"), eq(HttpMethod.DELETE), isNull(), eq(DeleteEmployeeResponse.class));
    }

    @Test
    void testDeleteEmployeeById_EmployeeNotFound() throws JsonProcessingException {
        // Arrange
        when(restTemplate.exchange(contains("/employee/999"), eq(HttpMethod.GET), isNull(), eq(EmployeeResponse.class)))
                .thenThrow(new RuntimeException("Not found"));

        // Act
        String result = employeeService.deleteEmployeeById("999");

        // Assert
        assertNull(result);
        verify(restTemplate, never())
                .exchange(contains("/delete"), eq(HttpMethod.DELETE), isNull(), eq(DeleteEmployeeResponse.class));
    }
}
