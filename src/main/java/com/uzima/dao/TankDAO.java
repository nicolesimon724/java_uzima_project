package com.uzima.dao;

import com.uzima.models.TankCharge;
import com.uzima.utils.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TankDAO {
  public void insert(TankCharge t) throws SQLException {
    String sql = "INSERT INTO tank_charges (capacity_litres, cost) VALUES (?, ?)";
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
      ps.setInt(1, t.getCapacityLitres());
      ps.setDouble(2, t.getCost());
      ps.executeUpdate();
      try (ResultSet rs = ps.getGeneratedKeys()) {
        if (rs.next())
          t.setId(rs.getInt(1));
      }
    }
  }

  public void update(TankCharge t) throws SQLException {
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("UPDATE tank_charges SET capacity_litres=?, cost=? WHERE id=?")) {
      ps.setInt(1, t.getCapacityLitres());
      ps.setDouble(2, t.getCost());
      ps.setInt(3, t.getId());
      ps.executeUpdate();
    }
  }

  public void delete(int id) throws SQLException {
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("DELETE FROM tank_charges WHERE id=?")) {
      ps.setInt(1, id);
      ps.executeUpdate();
    }
  }

  public TankCharge findById(int id) throws SQLException {
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM tank_charges WHERE id=?")) {
      ps.setInt(1, id);
      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next())
          return new TankCharge(rs.getInt("id"), rs.getInt("capacity_litres"), rs.getDouble("cost"));
      }
    }
    return null;
  }

  public List<TankCharge> findAll() throws SQLException {
    List<TankCharge> list = new ArrayList<>();
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM tank_charges")) {
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next())
          list.add(new TankCharge(rs.getInt("id"), rs.getInt("capacity_litres"), rs.getDouble("cost")));
      }
    }
    return list;
  }
}
