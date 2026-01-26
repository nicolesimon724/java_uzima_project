package com.uzima.dao;

import com.uzima.models.PumpType;
import com.uzima.utils.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PumpDAO {
  public void insert(PumpType p) throws SQLException {
    String sql = "INSERT INTO pump_types (name, base_cost) VALUES (?, ?)";
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
      ps.setString(1, p.getName());
      ps.setDouble(2, p.getBaseCost());
      ps.executeUpdate();
      try (ResultSet rs = ps.getGeneratedKeys()) {
        if (rs.next())
          p.setId(rs.getInt(1));
      }
    }
  }

  public void update(PumpType p) throws SQLException {
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("UPDATE pump_types SET name=?, base_cost=? WHERE id=?")) {
      ps.setString(1, p.getName());
      ps.setDouble(2, p.getBaseCost());
      ps.setInt(3, p.getId());
      ps.executeUpdate();
    }
  }

  public void delete(int id) throws SQLException {
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("DELETE FROM pump_types WHERE id=?")) {
      ps.setInt(1, id);
      ps.executeUpdate();
    }
  }

  public PumpType findById(int id) throws SQLException {
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM pump_types WHERE id=?")) {
      ps.setInt(1, id);
      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next())
          return new PumpType(rs.getInt("id"), rs.getString("name"), rs.getDouble("base_cost"));
      }
    }
    return null;
  }

  public List<PumpType> findAll() throws SQLException {
    List<PumpType> list = new ArrayList<>();
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM pump_types")) {
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next())
          list.add(new PumpType(rs.getInt("id"), rs.getString("name"), rs.getDouble("base_cost")));
      }
    }
    return list;
  }
}
