package com.jdbc.util;

public class QueryUtil {
    public static String insertEmployeeQuery(){
        return "INSERT INTO EMPLOYEE INFO(EMPLOYEE_NAME, EMPLOYEE_ADDRESS, EMPLOYEE_SALARY) VALUES (?,?,?)";
    }
}

