package com.jdbc.practice.dao;

import java.util.List;
import com.jdbc.practice.bean.EmployeeBean;

public interface EmployeeDAO {

    boolean addEmployee(EmployeeBean employee);

    List<EmployeeBean> getAllEmployees();

    EmployeeBean getEmployeeById(int employeeId);

    boolean updateEmployeeSalary(int employeeId, double salary);

    boolean deleteEmployee(int employeeId);

}
