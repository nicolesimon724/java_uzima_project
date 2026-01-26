package com.uzima.dao;

import com.uzima.models.Client;
import com.uzima.utils.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientDAO {
  public void insert(Client c) throws SQLException {
    String sql = "INSERT INTO clients (name, category, address, phone, borehole_location) VALUES (?, ?, ?, ?, ?)";
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
      ps.setString(1, c.getName());
      ps.setString(2, c.getCategory());
      ps.setString(3, c.getAddress());
      ps.setString(4, c.getPhone());
      ps.setString(5, c.getBoreholeLocation());
      ps.executeUpdate();
      try (ResultSet rs = ps.getGeneratedKeys()) {
        if (rs.next())
          c.setId(rs.getInt(1));
      }
    }
  }

  public void update(Client c) throws SQLException {
    String sql = "UPDATE clients SET name=?, category=?, address=?, phone=?, borehole_location=? WHERE id=?";
    try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setString(1, c.getName());
      ps.setString(2, c.getCategory());
      ps.setString(3, c.getAddress());
      ps.setString(4, c.getPhone());
      ps.setString(5, c.getBoreholeLocation());
      ps.setInt(6, c.getId());
      ps.executeUpdate();
    }
  }

  public void delete(int id) throws SQLException {
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("DELETE FROM clients WHERE id=?")) {
      ps.setInt(1, id);
      ps.executeUpdate();
    }
  }

  public Client findById(int id) throws SQLException {
    String sql = "SELECT * FROM clients WHERE id = ?";
    try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, id);
      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) {
          Client c = new Client();
          c.setId(rs.getInt("id"));
          c.setName(rs.getString("name"));
          c.setCategory(rs.getString("category"));
          c.setAddress(rs.getString("address"));
          c.setPhone(rs.getString("phone"));
          c.setBoreholeLocation(rs.getString("borehole_location"));
          return c;
        }
      }
    }
    return null;
  }

  public List<Client> findAll() throws SQLException {
    List<Client> list = new ArrayList<>();
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM clients")) {
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          Client c = new Client();
          c.setId(rs.getInt("id"));
          c.setName(rs.getString("name"));
          c.setCategory(rs.getString("category"));
          c.setAddress(rs.getString("address"));
          c.setPhone(rs.getString("phone"));
          c.setBoreholeLocation(rs.getString("borehole_location"));
          list.add(c);
        }
      }
    }
    return list;
  }
}
