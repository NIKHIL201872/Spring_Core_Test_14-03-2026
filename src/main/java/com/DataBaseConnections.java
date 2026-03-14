package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;


@Component
@ComponentScan(basePackages="com")
@PropertySource("com/application.properties")
public class DataBaseConnections {
	@Value("${mysqlurl}")
	private String url;
	@Value("${mysqlpassword}")
	private String password;
	@Value("${mysqluser}")
	private String user;
	@Value("${mysqlDriverClass}")
	private String driverClassName;
	
	
	
	public Connection mysqlDbConnections() {
		System.out.println("This is data base connection");
		Connection c=null;
		try {
			Class.forName(driverClassName);
			c=DriverManager.getConnection(url, user, password);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return c;
	}
	public void oracleDbConnections() {
		System.out.println("This is data base connection");
		
		try {
			DriverManager.getConnection("oracleurl", "oracleuser", "oraclepassword");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	@Override
	public String toString() {
		return "DataBaseConnections [url=" + url + ", password=" + password + ", user=" + user + ", driverClassName="
				+ driverClassName + "]";
	}
	
}
