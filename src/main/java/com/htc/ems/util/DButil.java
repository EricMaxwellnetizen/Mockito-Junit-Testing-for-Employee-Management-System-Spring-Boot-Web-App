package com.htc.ems.util;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;


public class DButil {

    public static Connection getConnection() {
        Properties prop = new Properties();

        // load properties using FileInputStream in try-with-resources
        try (FileInputStream fis = new FileInputStream("db.properties")) {
            prop.load(fis);
        } catch (FileNotFoundException e1) {
            System.err.println("db.properties not found: " + e1.getMessage());
        } catch (IOException e1) {
            System.err.println("Error reading db.properties: " + e1.getMessage());
        }

        Connection con = null;
        try {
            String driver = prop.getProperty("driver");
            if (driver != null && !driver.isBlank()) {
                Class.forName(driver);
            }
            String url = prop.getProperty("url");
            String user = prop.getProperty("user");
            String password = prop.getProperty("password");

            if (url == null || url.isBlank()) {
                throw new IllegalStateException("Database URL not configured in db.properties");
            }

            con = DriverManager.getConnection(url, user, password);
            return con;
        } catch (Exception e) {
            // print stacktrace so failures are visible during development
            e.printStackTrace();
        }
        return con;
    }
}