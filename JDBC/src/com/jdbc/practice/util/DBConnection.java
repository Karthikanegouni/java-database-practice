package com.jdbc.practice.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	private static String URl = "jdbc:mysql://localhost:3306/employee";
	private static String USERNAME = "root";
	private static String PASSWORD = "root";

	private static Connection connection = null;

	public static Connection getDBConnection() {

		try {
			connection = DriverManager.getConnection(URl, USERNAME, PASSWORD);
			return connection;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return connection;
	}

	public static void destroyDBConnection() {
		try {
			if (connection != null && !connection.isClosed()) {
				connection.close();
			} else {
				System.out.println("No connection to close");

			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
