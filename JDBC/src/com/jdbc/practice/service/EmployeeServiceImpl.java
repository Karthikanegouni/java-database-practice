package com.jdbc.practice.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.jdbc.practice.bean.EmployeeBean;
import com.jdbc.practice.dao.EmployeeDAO;
import com.jdbc.practice.dao.EmployeeDAOImpl;
import com.jdbc.practice.exception.EmployeeNotFoundException;
import com.jdbc.practice.util.DBConnection;

public class EmployeeServiceImpl implements EmployeeService {
	EmployeeDAOImpl empDao = new EmployeeDAOImpl();

	@Override
	public boolean addEmployee(EmployeeBean employee) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public List<EmployeeBean> getAllEmployees() {
		EmployeeDAO employeeDAO = new EmployeeDAOImpl();
		return employeeDAO.getAllEmployees();
	}

	@Override
	public EmployeeBean getEmployeeById(int employeeId) throws EmployeeNotFoundException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean updateEmployeeSalary(int employeeId, double salary) throws EmployeeNotFoundException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean deleteEmployee(int employeeId) throws EmployeeNotFoundException {
		// TODO Auto-generated method stub
		return false;
	}

}
