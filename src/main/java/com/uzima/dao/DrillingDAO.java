package com.uzima.dao;

import com.uzima.models.DrillingType;
import com.uzima.utils.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DrillingDAO {
  public void insert(DrillingType d) throws SQLException {
    String sql = "INSERT INTO drilling_types (name, down_payment) VALUES (?, ?)";
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
      ps.setString(1, d.getName());
      ps.setDouble(2, d.getDownPayment());
      ps.executeUpdate();
      try (ResultSet rs = ps.getGeneratedKeys()) {
        if (rs.next())
          d.setId(rs.getInt(1));
      }
    }
  }

  public void update(DrillingType d) throws SQLException {
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("UPDATE drilling_types SET name=?, down_payment=? WHERE id=?")) {
      ps.setString(1, d.getName());
      ps.setDouble(2, d.getDownPayment());
      ps.setInt(3, d.getId());
      ps.executeUpdate();
    }
  }

  public void delete(int id) throws SQLException {
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("DELETE FROM drilling_types WHERE id=?")) {
      ps.setInt(1, id);
      ps.executeUpdate();
    }
  }

  public DrillingType findById(int id) throws SQLException {
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM drilling_types WHERE id=?")) {
      ps.setInt(1, id);
      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next())
          return new DrillingType(rs.getInt("id"), rs.getString("name"), rs.getDouble("down_payment"));
      }
    }
    return null;
  }

  public List<DrillingType> findAll() throws SQLException {
    List<DrillingType> list = new ArrayList<>();
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM drilling_types")) {
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next())
          list.add(new DrillingType(rs.getInt("id"), rs.getString("name"), rs.getDouble("down_payment")));
      }
    }
    return list;
  }
}
