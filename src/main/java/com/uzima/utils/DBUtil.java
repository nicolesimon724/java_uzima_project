package com.uzima.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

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
  private static final String URL = "jdbc:sqlite:uzima.db";

  static {
    try {
      Class.forName("com.mysql.cj.jdbc.Driver");
    } catch (ClassNotFoundException ex) {
      System.err.println("sqllite JDBC Driver not found.");
      ex.printStackTrace();
    }
  }

  public static Connection getConnection() throws SQLException {
    Connection con = DriverManager.getConnection(URL);
    Statement st = con.createStatement();
    st.execute("PRAGMA foreign_keys = ON;");
    return con;
  }
}
