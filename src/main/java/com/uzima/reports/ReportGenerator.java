package com.uzima.reports;

import com.uzima.dao.TransactionDAO;
import com.uzima.dao.ClientDAO;
import com.uzima.models.Transaction;
import com.uzima.models.Client;
import com.uzima.services.BillingService;

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * ReportGenerator: generates required reports:
 * - total payable per client
 * - plumbing totals
 * - tax per client
 * - total survey & authority fees
 * - revenue per service
 */
public class ReportGenerator {
  private TransactionDAO transactionDAO = new TransactionDAO();
  private ClientDAO clientDAO = new ClientDAO();
  private BillingService billingService = new BillingService();

  private JFrame parent;

  public ReportGenerator(JFrame parent) {
    this.parent = parent;
  }

  public void showReports() throws SQLException {
    StringBuilder sb = new StringBuilder();
    sb.append("UZIMA REPORTS\n\n");

    // total payable per client and tax per client
    List<Transaction> all = transactionDAO.findAll();
    double plumbingTotal = 0.0;
    double surveyAuthoritySum = 0.0;

    sb.append("Per client totals:\n");
    for (Transaction t : all) {
      Client c = clientDAO.findById(t.getClientId());
      double subtotal = billingService.computeSubTotal(t);
      double tax = billingService.computeTax(t);
      double total = billingService.computeTotalPayable(t);
      sb.append(String.format("Client: %s | TxID: %d | Subtotal: Ksh %.2f | Tax: Ksh %.2f | Total: Ksh %.2f\n",
          c.getName(), t.getId(), subtotal, tax, total));
      plumbingTotal += billingService.computePlumbingCost(t);
      surveyAuthoritySum += t.getSurveyFee() + t.getLocalAuthorityFee();
    }

    sb.append(String.format("\nTotal plumbing charges across all clients: Ksh %.2f\n", plumbingTotal));
    sb.append(String.format("Total Survey & Local Authority fees collected: Ksh %.2f\n\n", surveyAuthoritySum));

    // revenue per service
    Map<String, Double> rev = billingService.computeRevenueSummary();
    sb.append("Revenue per service:\n");
    sb.append(String.format("Drilling: Ksh %.2f\n", rev.get("drilling")));
    sb.append(String.format("Pump: Ksh %.2f\n", rev.get("pump")));
    sb.append(String.format("Tank: Ksh %.2f\n", rev.get("tank")));
    sb.append(String.format("Plumbing: Ksh %.2f\n", rev.get("plumbing")));
    sb.append(String.format("Survey & Authority: Ksh %.2f\n", rev.get("survey_authority")));
    sb.append(String.format("Tax: Ksh %.2f\n", rev.get("tax")));
    sb.append(String.format("Total revenue: Ksh %.2f\n", rev.get("total")));

    JTextArea ta = new JTextArea(sb.toString());
    ta.setEditable(false);
    JOptionPane.showMessageDialog(parent, new JScrollPane(ta), "Reports", JOptionPane.INFORMATION_MESSAGE);
  }
}
