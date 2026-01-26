package com.uzima.dao;

import com.uzima.models.PlumbingCharge;
import com.uzima.utils.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlumbingDAO {
  public void insert(PlumbingCharge p) throws SQLException {
    String sql = "INSERT INTO plumbing_charges (pipe_type, cost_per_meter, outlet_cost) VALUES (?, ?, ?)";
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
      ps.setString(1, p.getPipeType());
      ps.setDouble(2, p.getCostPerMeter());
      ps.setDouble(3, p.getOutletCost());
      ps.executeUpdate();
      try (ResultSet rs = ps.getGeneratedKeys()) {
        if (rs.next())
          p.setId(rs.getInt(1));
      }
    }
  }

  public void update(PlumbingCharge p) throws SQLException {
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn
            .prepareStatement("UPDATE plumbing_charges SET pipe_type=?, cost_per_meter=?, outlet_cost=? WHERE id=?")) {
      ps.setString(1, p.getPipeType());
      ps.setDouble(2, p.getCostPerMeter());
      ps.setDouble(3, p.getOutletCost());
      ps.setInt(4, p.getId());
      ps.executeUpdate();
    }
  }

  public void delete(int id) throws SQLException {
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("DELETE FROM plumbing_charges WHERE id=?")) {
      ps.setInt(1, id);
      ps.executeUpdate();
    }
  }

  public PlumbingCharge findById(int id) throws SQLException {
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM plumbing_charges WHERE id=?")) {
      ps.setInt(1, id);
      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next())
          return new PlumbingCharge(rs.getInt("id"), rs.getString("pipe_type"), rs.getDouble("cost_per_meter"),
              rs.getDouble("outlet_cost"));
      }
    }
    return null;
  }

  public List<PlumbingCharge> findAll() throws SQLException {
    List<PlumbingCharge> list = new ArrayList<>();
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM plumbing_charges")) {
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next())
          list.add(new PlumbingCharge(rs.getInt("id"), rs.getString("pipe_type"), rs.getDouble("cost_per_meter"),
              rs.getDouble("outlet_cost")));
      }
    }
    return list;
  }
}
