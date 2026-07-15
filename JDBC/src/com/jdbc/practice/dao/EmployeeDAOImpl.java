package com.jdbc.practice.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.jdbc.practice.bean.EmployeeBean;
import com.jdbc.practice.util.DBConnection;

public class EmployeeDAOImpl implements EmployeeDAO {

	@Override
	public boolean addEmployee(EmployeeBean employee) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public List<EmployeeBean> getAllEmployees() {
		String getAllEmployessQuery = "Select * from employee";
		List<EmployeeBean> employeeBeanList = new ArrayList<>();

		try (Connection connection = DBConnection.getDBConnection();
				PreparedStatement ps = connection.prepareStatement(getAllEmployessQuery);
				ResultSet rs = ps.executeQuery();) {
			while (rs.next()) {
				EmployeeBean employeeBean = new EmployeeBean();				
				employeeBean.setId(rs.getInt("id"));
				employeeBean.setName(rs.getString("name"));
				employeeBean.setRole(rs.getString("role"));
				employeeBean.setSalary(rs.getDouble("salary"));
				employeeBeanList.add(employeeBean);
				
			}
			return employeeBeanList;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return employeeBeanList;
	}

	@Override
	public EmployeeBean getEmployeeById(int employeeId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean updateEmployeeSalary(int employeeId, double salary) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean deleteEmployee(int employeeId) {
		// TODO Auto-generated method stub
		return false;
	}

}
