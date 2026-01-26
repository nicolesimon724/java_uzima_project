package com.uzima.ui;

import com.uzima.dao.TransactionDAO;
import com.uzima.dao.ClientDAO;
import com.uzima.models.Transaction;
import com.uzima.models.Client;
import com.uzima.services.BillingService;

import javax.swing.*;
import java.awt.*;

public class InvoiceForm extends JDialog {
  private JTextField tfTransactionId = new JTextField();
  private JTextArea ta = new JTextArea();
  private TransactionDAO transactionDAO = new TransactionDAO();
  private ClientDAO clientDAO = new ClientDAO();
  private BillingService billingService = new BillingService();

  public InvoiceForm(JFrame owner) {
    super(owner, "Invoice / Summary", true);
    setSize(600, 500);
    setLocationRelativeTo(owner);
    init();
  }

  private void init() {
    JPanel top = new JPanel(new BorderLayout());
    top.add(new JLabel("Transaction ID: "), BorderLayout.WEST);
    top.add(tfTransactionId, BorderLayout.CENTER);
    JButton btn = new JButton("Load Invoice");
    top.add(btn, BorderLayout.EAST);

    ta.setEditable(false);
    add(top, BorderLayout.NORTH);
    add(new JScrollPane(ta), BorderLayout.CENTER);

    btn.addActionListener(e -> {
      try {
        int txId = Integer.parseInt(tfTransactionId.getText().trim());
        Transaction tx = transactionDAO.findById(txId);
        if (tx == null) {
          JOptionPane.showMessageDialog(this, "Transaction not found");
          return;
        }
        Client c = clientDAO.findById(tx.getClientId());
        StringBuilder sb = new StringBuilder();
        sb.append("Invoice for Client: ").append(c.getName()).append("\n");
        sb.append("Category: ").append(c.getCategory()).append("\n");
        sb.append("Transaction ID: ").append(tx.getId()).append("\n\n");

        double drilling = billingService.computeDrillingCost(tx);
        double pump = billingService.computePumpCost(tx);
        double tank = billingService.computeTankCost(tx);
        double plumbing = billingService.computePlumbingCost(tx);
        double fees = tx.getSurveyFee() + tx.getLocalAuthorityFee();
        double subtotal = billingService.computeSubTotal(tx);
        double tax = billingService.computeTax(tx);
        double total = billingService.computeTotalPayable(tx);

        sb.append(String.format("Drilling cost: Ksh %.2f\n", drilling));
        sb.append(String.format("Pump installation cost: Ksh %.2f\n", pump));
        sb.append(String.format("Tank cost: Ksh %.2f\n", tank));
        sb.append(String.format("Plumbing cost: Ksh %.2f\n", plumbing));
        sb.append(String.format("Survey + Local Authority fees: Ksh %.2f\n", fees));
        sb.append(String.format("Sub-total: Ksh %.2f\n", subtotal));
        sb.append(String.format("Tax @16%%: Ksh %.2f\n", tax));
        sb.append(String.format("Total payable: Ksh %.2f\n", total));

        ta.setText(sb.toString());
      } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
      }
    });
  }
}
