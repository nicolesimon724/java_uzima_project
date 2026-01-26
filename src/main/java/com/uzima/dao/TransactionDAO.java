package com.uzima.dao;

import com.uzima.models.Transaction;
import com.uzima.utils.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {
  public void insert(Transaction t) throws SQLException {
    String sql = "INSERT INTO transactions (client_id, drilling_type_id, pump_type_id, tank_charge_id, plumbing_id, depth_m, height_m, pipe_length_m, pipe_diameter_in, outlets, survey_fee, local_authority_fee) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
      ps.setInt(1, t.getClientId());
      if (t.getDrillingTypeId() != null)
        ps.setInt(2, t.getDrillingTypeId());
      else
        ps.setNull(2, Types.INTEGER);
      if (t.getPumpTypeId() != null)
        ps.setInt(3, t.getPumpTypeId());
      else
        ps.setNull(3, Types.INTEGER);
      if (t.getTankChargeId() != null)
        ps.setInt(4, t.getTankChargeId());
      else
        ps.setNull(4, Types.INTEGER);
      if (t.getPlumbingId() != null)
        ps.setInt(5, t.getPlumbingId());
      else
        ps.setNull(5, Types.INTEGER);
      ps.setInt(6, t.getDepthM());
      ps.setInt(7, t.getHeightM());
      ps.setDouble(8, t.getPipeLengthM());
      ps.setDouble(9, t.getPipeDiameterIn());
      ps.setInt(10, t.getOutlets());
      ps.setDouble(11, t.getSurveyFee());
      ps.setDouble(12, t.getLocalAuthorityFee());
      ps.executeUpdate();
      try (ResultSet rs = ps.getGeneratedKeys()) {
        if (rs.next())
          t.setId(rs.getInt(1));
      }
    }
  }

  public void update(Transaction t) throws SQLException {
    String sql = "UPDATE transactions SET client_id=?, drilling_type_id=?, pump_type_id=?, tank_charge_id=?, plumbing_id=?, depth_m=?, height_m=?, pipe_length_m=?, pipe_diameter_in=?, outlets=?, survey_fee=?, local_authority_fee=? WHERE id=?";
    try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, t.getClientId());
      if (t.getDrillingTypeId() != null)
        ps.setInt(2, t.getDrillingTypeId());
      else
        ps.setNull(2, Types.INTEGER);
      if (t.getPumpTypeId() != null)
        ps.setInt(3, t.getPumpTypeId());
      else
        ps.setNull(3, Types.INTEGER);
      if (t.getTankChargeId() != null)
        ps.setInt(4, t.getTankChargeId());
      else
        ps.setNull(4, Types.INTEGER);
      if (t.getPlumbingId() != null)
        ps.setInt(5, t.getPlumbingId());
      else
        ps.setNull(5, Types.INTEGER);
      ps.setInt(6, t.getDepthM());
      ps.setInt(7, t.getHeightM());
      ps.setDouble(8, t.getPipeLengthM());
      ps.setDouble(9, t.getPipeDiameterIn());
      ps.setInt(10, t.getOutlets());
      ps.setDouble(11, t.getSurveyFee());
      ps.setDouble(12, t.getLocalAuthorityFee());
      ps.setInt(13, t.getId());
      ps.executeUpdate();
    }
  }

  public void delete(int id) throws SQLException {
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("DELETE FROM transactions WHERE id = ?")) {
      ps.setInt(1, id);
      ps.executeUpdate();
    }
  }

  public Transaction findById(int id) throws SQLException {
    String sql = "SELECT * FROM transactions WHERE id = ?";
    try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
      ps.setInt(1, id);
      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) {
          Transaction t = new Transaction();
          t.setId(rs.getInt("id"));
          t.setClientId(rs.getInt("client_id"));
          t.setDrillingTypeId((Integer) (rs.getObject("drilling_type_id")));
          t.setPumpTypeId((Integer) (rs.getObject("pump_type_id")));
          t.setTankChargeId((Integer) (rs.getObject("tank_charge_id")));
          t.setPlumbingId((Integer) (rs.getObject("plumbing_id")));
          t.setDepthM(rs.getInt("depth_m"));
          t.setHeightM(rs.getInt("height_m"));
          t.setPipeLengthM(rs.getDouble("pipe_length_m"));
          t.setPipeDiameterIn(rs.getDouble("pipe_diameter_in"));
          t.setOutlets(rs.getInt("outlets"));
          t.setSurveyFee(rs.getDouble("survey_fee"));
          t.setLocalAuthorityFee(rs.getDouble("local_authority_fee"));
          return t;
        }
      }
    }
    return null;
  }

  public List<Transaction> findAll() throws SQLException {
    List<Transaction> list = new ArrayList<>();
    String sql = "SELECT * FROM transactions";
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()) {
      while (rs.next()) {
        Transaction t = new Transaction();
        t.setId(rs.getInt("id"));
        t.setClientId(rs.getInt("client_id"));
        t.setDrillingTypeId((Integer) (rs.getObject("drilling_type_id")));
        t.setPumpTypeId((Integer) (rs.getObject("pump_type_id")));
        t.setTankChargeId((Integer) (rs.getObject("tank_charge_id")));
        t.setPlumbingId((Integer) (rs.getObject("plumbing_id")));
        t.setDepthM(rs.getInt("depth_m"));
        t.setHeightM(rs.getInt("height_m"));
        t.setPipeLengthM(rs.getDouble("pipe_length_m"));
        t.setPipeDiameterIn(rs.getDouble("pipe_diameter_in"));
        t.setOutlets(rs.getInt("outlets"));
        t.setSurveyFee(rs.getDouble("survey_fee"));
        t.setLocalAuthorityFee(rs.getDouble("local_authority_fee"));
        list.add(t);
      }
    }
    return list;
  }
}
