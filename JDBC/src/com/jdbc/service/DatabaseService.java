package com.jdbc.service;

import com.jdbc.model.Employee;
import com.jdbc.util.DatabaseUtil;
import com.jdbc.util.QueryUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DatabaseService {

    DatabaseUtil databaseUtil = new DatabaseUtil();

    public void insertEmployee(Employee employee) throws SQLException {

        try (Connection connection = databaseUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(QueryUtil.insertEmployeeQuery())) {

            preparedStatement.setString(1, employee.getEmployeeName());
            preparedStatement.setString(2, employee.getEmployeeAddress());
            preparedStatement.setDouble(3, employee.getEmployeeSalary());

            int rows = preparedStatement.executeUpdate();
            if(rows>0){
                System.out.println("Records created successfully");
            }
            else{
                System.out.println("Insert record failed");
            }
        }
    }
}
