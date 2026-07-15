package com.jdbc.practice.service;

import java.sql.SQLException;
import java.util.List;

import com.jdbc.practice.bean.EmployeeBean;
import com.jdbc.practice.exception.EmployeeNotFoundException;

public interface EmployeeService {

    boolean addEmployee(EmployeeBean employee);

    List<EmployeeBean> getAllEmployees() throws SQLException;

    EmployeeBean getEmployeeById(int employeeId) throws EmployeeNotFoundException;

    boolean updateEmployeeSalary(int employeeId, double salary)
            throws EmployeeNotFoundException;

    boolean deleteEmployee(int employeeId)
            throws EmployeeNotFoundException;

}