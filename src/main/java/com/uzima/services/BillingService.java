package com.uzima.services;

import com.uzima.dao.*;
import com.uzima.models.*;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * BillingService implements the business logic:
 * - compute survey/local authority fees (based on client category)
 * - drilling cost (down payment from drilling_types)
 * - pump installation cost = pump base cost + depth cost + height cost
 * - plumbing charges based on pipe type, length and outlets
 * - tax 16% applied to total service cost (services & supply)
 */
public class BillingService {
  public static final double TAX_RATE = 0.16;

  private DrillingDAO drillingDAO = new DrillingDAO();
  private PumpDAO pumpDAO = new PumpDAO();
  private TankDAO tankDAO = new TankDAO();
  private PlumbingDAO plumbingDAO = new PlumbingDAO();
  private TransactionDAO transactionDAO = new TransactionDAO();

  // get survey and local authority fees via category (from problem statement)
  public Map<String, Double> getSurveyAndAuthorityByCategory(String category) {
    Map<String, Double> fees = new HashMap<>();
    switch (category) {
      case "Industrial":
        fees.put("survey", 20000.0);
        fees.put("authority", 50000.0);
        break;
      case "Commercial":
        fees.put("survey", 15000.0);
        fees.put("authority", 30000.0);
        break;
      default: // Domestic
        fees.put("survey", 7000.0);
        fees.put("authority", 10000.0);
        break;
    }
    return fees;
  }

  // depth/height cost per meter according to Table 4
  public double costPerMeterForDepthOrHeight(int m) {
    if (m <= 0)
      return 0.0;
    if (m <= 100)
      return 1000.0;
    if (m <= 200)
      return 1500.0;
    if (m <= 300)
      return 2000.0;
    return 2500.0;
  }

  // compute drilling cost: down payment only in this model
  public double computeDrillingCost(Transaction tx) throws SQLException {
    if (tx.getDrillingTypeId() == null)
      return 0.0;
    DrillingType dt = drillingDAO.findById(tx.getDrillingTypeId());
    return dt != null ? dt.getDownPayment() : 0.0;
  }

  // compute pump installation cost: base cost + depthCost + heightCost
  public double computePumpCost(Transaction tx) throws SQLException {
    if (tx.getPumpTypeId() == null)
      return 0.0;
    PumpType p = pumpDAO.findById(tx.getPumpTypeId());
    double base = p != null ? p.getBaseCost() : 0.0;
    double depthCost = tx.getDepthM() * costPerMeterForDepthOrHeight(tx.getDepthM());
    double heightCost = tx.getHeightM() * costPerMeterForDepthOrHeight(tx.getHeightM());
    return base + depthCost + heightCost;
  }

  public double computeTankCost(Transaction tx) throws SQLException {
    if (tx.getTankChargeId() == null)
      return 0.0;
    TankCharge t = tankDAO.findById(tx.getTankChargeId());
    return t != null ? t.getCost() : 0.0;
  }

  public double computePlumbingCost(Transaction tx) throws SQLException {
    if (tx.getPlumbingId() == null)
      return 0.0;
    PlumbingCharge p = plumbingDAO.findById(tx.getPlumbingId());
    if (p == null)
      return 0.0;
    double pipeCost = p.getCostPerMeter() * tx.getPipeLengthM();
    double outletCost = p.getOutletCost() * tx.getOutlets();
    return pipeCost + outletCost;
  }

  // tax on (drilling + pump + tank + plumbing + survey + authority)
  public double computeTax(Transaction tx) throws SQLException {
    double subtotal = computeSubTotal(tx);
    return subtotal * TAX_RATE;
  }

  public double computeSubTotal(Transaction tx) throws SQLException {
    double drilling = computeDrillingCost(tx);
    double pump = computePumpCost(tx);
    double tank = computeTankCost(tx);
    double plumbing = computePlumbingCost(tx);
    double fees = tx.getSurveyFee() + tx.getLocalAuthorityFee();
    return drilling + pump + tank + plumbing + fees;
  }

  public double computeTotalPayable(Transaction tx) throws SQLException {
    double subtotal = computeSubTotal(tx);
    double tax = subtotal * TAX_RATE;
    return subtotal + tax;
  }

  // aggregated company revenue by service type across all transactions
  public Map<String, Double> computeRevenueSummary() throws SQLException {
    List<Transaction> all = transactionDAO.findAll();
    Map<String, Double> sums = new HashMap<>();
    sums.put("drilling", 0.0);
    sums.put("pump", 0.0);
    sums.put("tank", 0.0);
    sums.put("plumbing", 0.0);
    sums.put("survey_authority", 0.0);
    sums.put("tax", 0.0);
    sums.put("total", 0.0);

    for (Transaction t : all) {
      double drilling = computeDrillingCost(t);
      double pump = computePumpCost(t);
      double tank = computeTankCost(t);
      double plumbing = computePlumbingCost(t);
      double fees = t.getSurveyFee() + t.getLocalAuthorityFee();
      double subtotal = drilling + pump + tank + plumbing + fees;
      double tax = subtotal * TAX_RATE;
      double total = subtotal + tax;

      sums.put("drilling", sums.get("drilling") + drilling);
      sums.put("pump", sums.get("pump") + pump);
      sums.put("tank", sums.get("tank") + tank);
      sums.put("plumbing", sums.get("plumbing") + plumbing);
      sums.put("survey_authority", sums.get("survey_authority") + fees);
      sums.put("tax", sums.get("tax") + tax);
      sums.put("total", sums.get("total") + total);
    }
    return sums;
  }
}
