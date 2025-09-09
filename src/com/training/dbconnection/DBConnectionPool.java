package com.training.dbconnection;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.beans.PropertyVetoException;
import com.mchange.v2.c3p0.ComboPooledDataSource;

public class DBConnectionPool {

	private static ComboPooledDataSource dataSource;

	static {

		try {

			dataSource = new ComboPooledDataSource();
			Properties properties = new Properties();
			// Loading properties file

			InputStream inputStream = new FileInputStream("resources/db.properties");
			properties.load(inputStream);

			dataSource.setDriverClass(properties.getProperty("DRIVER_CLASS")); // loads the jdbc driver
			dataSource.setJdbcUrl(properties.getProperty("CONNECTION_STRING"));
			dataSource.setUser(properties.getProperty("USER"));
			dataSource.setPassword(properties.getProperty("PASSWORD"));

			// the settings below are optional 
			// c3p0 can work with defaults

			dataSource.setInitialPoolSize(5);  //at starting, 5 connections will be present - (connections ~ queries) for each query a connection should be made
			dataSource.setMinPoolSize(5); //at least 5 connections will always be present
			dataSource.setAcquireIncrement(5); //when 6th person comes, another 5 connections give
			dataSource.setMaxPoolSize(20); //max connections allowed are 20 here

		} catch (IOException | PropertyVetoException e) {

			e.printStackTrace();

		}

	}

	public static javax.sql.DataSource getDataSource() {

		return dataSource;

	}

}