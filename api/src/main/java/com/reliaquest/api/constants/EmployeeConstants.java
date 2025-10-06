package com.reliaquest.api.constants;

public class EmployeeConstants {

    private EmployeeConstants() {
        // private constructor to hide implicit public one
    }

    public static class ApiResponseCodes {

        public static final String HTTP_OK = "200";
        public static final String HTTP_INTERNAL_SERVER_ERROR = "500";

        private ApiResponseCodes() {
            // private constructor to hide implicit public one
        }
    }

    public static class SUMMARY {

        public static final String GET_ALL_EMPLOYEES = "Get all employees";
        public static final String SEARCH_EMPLOYEES_BY_NAME = "Search employees by name";
        public static final String GET_EMPLOYEE_BY_ID = "Get employee by ID";
        public static final String GET_HIGHEST_SALARY = "Get highest salary";
        public static final String CREATE_EMPLOYEE = "Create employee";
        public static final String DELETE_EMPLOYEE = "Delete employee by ID";
        public static final String TOP_TEN = "Get top 10 highest earning employees";

        private SUMMARY() {
            // private constructor to hide implicit public one
        }
    }

    public static class DESCRIPTION {

        public static final String GET_ALL_EMPLOYEES = "Fetch all employees";
        public static final String SEARCH_EMPLOYEES_BY_NAME =
                "Fetch all employees whose name contains or matches the input string";
        public static final String GET_EMPLOYEE_BY_ID = "Fetch an employee by their ID";
        public static final String GET_HIGHEST_SALARY = "Fetch the highest salary among all employees";
        public static final String CREATE_EMPLOYEE = "Create a new employee";
        public static final String DELETE_EMPLOYEE = "Delete an employee by their ID";
        public static final String TOP_TEN = "Fetch the top 10 highest earning employees";

        private DESCRIPTION() {
            // private constructor to hide implicit public one
        }
    }

    public static class ApiResponseMessages {

        public static final String SYSTEM_ERROR = "System Error";

        private ApiResponseMessages() {
            // private constructor to hide implicit public one
        }
    }

    public static class ApiPaths {

        public static final String BASE_PATH = "/api/employees";
        public static final String SEARCH_EMPLOYEES_BY_NAME = "/search/{name}";
        public static final String GET_EMPLOYEE_BY_ID = "/{id}";
        public static final String GET_HIGHEST_SALARY = "/highest-salary";
        public static final String DELETE_EMPLOYEE = "/{id}";
        public static final String TOP_TEN = "/top10";

        private ApiPaths() {
            // private constructor to hide implicit public one
        }
    }
}
