package com.uzima.dao;

import com.uzima.models.Payment;
import com.uzima.utils.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {
  public void insert(Payment p) throws SQLException {
    String sql = "INSERT INTO payments (transaction_id, amount, method) VALUES (?, ?, ?)";
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
      ps.setInt(1, p.getTransactionId());
      ps.setDouble(2, p.getAmount());
      ps.setString(3, p.getMethod());
      ps.executeUpdate();
      try (ResultSet rs = ps.getGeneratedKeys()) {
        if (rs.next())
          p.setId(rs.getInt(1));
      }
    }
  }

  public void update(Payment p) throws SQLException {
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn
            .prepareStatement("UPDATE payments SET transaction_id=?, amount=?, method=? WHERE id=?")) {
      ps.setInt(1, p.getTransactionId());
      ps.setDouble(2, p.getAmount());
      ps.setString(3, p.getMethod());
      ps.setInt(4, p.getId());
      ps.executeUpdate();
    }
  }

  public void delete(int id) throws SQLException {
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("DELETE FROM payments WHERE id=?")) {
      ps.setInt(1, id);
      ps.executeUpdate();
    }
  }

  public Payment findById(int id) throws SQLException {
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM payments WHERE id=?")) {
      ps.setInt(1, id);
      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) {
          Payment p = new Payment();
          p.setId(rs.getInt("id"));
          p.setTransactionId(rs.getInt("transaction_id"));
          p.setAmount(rs.getDouble("amount"));
          p.setMethod(rs.getString("method"));
          return p;
        }
      }
    }
    return null;
  }

  public List<Payment> findAll() throws SQLException {
    List<Payment> list = new ArrayList<>();
    try (Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM payments")) {
      try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
          Payment p = new Payment();
          p.setId(rs.getInt("id"));
          p.setTransactionId(rs.getInt("transaction_id"));
          p.setAmount(rs.getDouble("amount"));
          p.setMethod(rs.getString("method"));
          list.add(p);
        }
      }
    }
    return list;
  }
}
