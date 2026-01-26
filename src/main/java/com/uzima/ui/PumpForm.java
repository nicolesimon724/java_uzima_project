package com.uzima.ui;

import com.uzima.dao.ClientDAO;
import com.uzima.dao.PumpDAO;
import com.uzima.dao.TransactionDAO;
import com.uzima.models.Client;
import com.uzima.models.PumpType;
import com.uzima.models.Transaction;
import com.uzima.services.BillingService;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class PumpForm extends JDialog {
  private JComboBox<Client> cbClient;
  private JComboBox<PumpType> cbPump;
  private JTextField tfDepth = new JTextField("0");
  private JTextField tfHeight = new JTextField("0");
  private TransactionDAO transactionDAO = new TransactionDAO();
  private PumpDAO pumpDAO = new PumpDAO();
  private ClientDAO clientDAO = new ClientDAO();
  private BillingService billingService = new BillingService();

  public PumpForm(JFrame owner) {
    super(owner, "Pump Installation", true);
    setSize(500, 300);
    setLocationRelativeTo(owner);
    cbClient = new JComboBox<>();
    cbPump = new JComboBox<>();
    init();
  }

  private void init() {
    try {
      for (Client c : clientDAO.findAll())
        cbClient.addItem(c);
      for (PumpType p : pumpDAO.findAll())
        cbPump.addItem(p);
    } catch (SQLException ex) {
      ex.printStackTrace();
    }

    JPanel p = new JPanel(new GridLayout(5, 2, 5, 5));
    p.add(new JLabel("Client:"));
    p.add(cbClient);
    p.add(new JLabel("Pump Type:"));
    p.add(cbPump);
    p.add(new JLabel("Depth (m):"));
    p.add(tfDepth);
    p.add(new JLabel("Tank Height (m):"));
    p.add(tfHeight);

    JButton btn = new JButton("Save");
    btn.addActionListener(e -> {
      try {
        Client c = (Client) cbClient.getSelectedItem();
        PumpType pType = (PumpType) cbPump.getSelectedItem();
        if (c == null || pType == null) {
          JOptionPane.showMessageDialog(this, "Select client and pump type");
          return;
        }

        Transaction tx = new Transaction();
        tx.setClientId(c.getId());
        tx.setPumpTypeId(pType.getId());
        tx.setDepthM(Integer.parseInt(tfDepth.getText().trim()));
        tx.setHeightM(Integer.parseInt(tfHeight.getText().trim()));
        tx.setSurveyFee(billingService.getSurveyAndAuthorityByCategory(c.getCategory()).get("survey"));
        tx.setLocalAuthorityFee(billingService.getSurveyAndAuthorityByCategory(c.getCategory()).get("authority"));

        transactionDAO.insert(tx);
        JOptionPane.showMessageDialog(this, "Pump transaction saved. ID: " + tx.getId());
        dispose();
      } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
      }
    });

    add(p, BorderLayout.CENTER);
    add(btn, BorderLayout.SOUTH);
  }
}
