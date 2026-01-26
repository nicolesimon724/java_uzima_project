package com.uzima.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBUtil - central utility for getting JDBC connections.
 * 
 * <p>
 * Makes a connection from JDBC driver manager
 * </p>
 *
 * @author Kelly
 */
public class DBUtil {
  private static final String URL = "jdbc:mariadb://localhost:3306/uzima";
  private static final String USER = "root";
  private static final String PASS = "kellyy";

  static {
    try {
      Class.forName("com.mysql.cj.jdbc.Driver");
    } catch (ClassNotFoundException ex) {
      System.err.println("MariaDB JDBC Driver not found.");
      ex.printStackTrace();
    }
  }

  public static Connection getConnection() throws SQLException {
    return DriverManager.getConnection(URL, USER, PASS);
  }
}
