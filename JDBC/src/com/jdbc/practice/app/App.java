package com.jdbc.practice.app;

import java.sql.SQLException;
import java.util.List;

import com.jdbc.practice.bean.EmployeeBean;
import com.jdbc.practice.service.EmployeeService;
import com.jdbc.practice.service.EmployeeServiceImpl;

public class App {

	public static void main(String[] args) throws SQLException {
		
		EmployeeService empservice = new EmployeeServiceImpl();
		List<EmployeeBean> employees = empservice.getAllEmployees();
		for(EmployeeBean emp:employees) {
			System.out.printf("%n%-5d %-15s %-10s %-10.2f",emp.getId(),emp.getName(),emp.getRole(),emp.getSalary());
		}

	}

}
