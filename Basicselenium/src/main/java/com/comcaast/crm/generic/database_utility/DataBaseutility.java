package com.comcaast.crm.generic.database_utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.mysql.cj.jdbc.Driver;
import java.sql.Statement;

public class DataBaseutility {

	Connection con;

	public void getDbconnection(String url, String username, String Password) {
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			Connection con = DriverManager.getConnection(url, username, Password);
		} catch (

		Exception e) {
			// TODO: handle exception
		}
	}

	public void getDbconnection() {
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);

			con = DriverManager.getConnection("jsbc:mysql://localhost:3306/projects", "root", "root");
		} catch (Exception e) {
		}
	}

	public void getDbClose(){
		try {
			con.close();
		} catch (Exception e) {
		}
	}
	
	public String getDbData(String query) {
		String data="";
		return data;
	}
	
	public void setDbValue(String query) {
		
	}
}
