package com.uzima.ui;

import com.uzima.dao.ClientDAO;
import com.uzima.dao.DrillingDAO;
import com.uzima.dao.TransactionDAO;
import com.uzima.models.Client;
import com.uzima.models.DrillingType;
import com.uzima.models.Transaction;
import com.uzima.services.BillingService;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class DrillingForm extends JDialog {
  private JComboBox<Client> cbClient;
  private JComboBox<DrillingType> cbDrill;
  private JTextField tfDepth = new JTextField("0");
  private JButton btnSave = new JButton("Save Transaction");

  private DrillingDAO drillingDAO = new DrillingDAO();
  private ClientDAO clientDAO = new ClientDAO();
  private TransactionDAO transactionDAO = new TransactionDAO();
  private BillingService billingService = new BillingService();

  public DrillingForm(JFrame owner) {
    super(owner, "Drilling Service", true);
    setSize(500, 300);
    setLocationRelativeTo(owner);
    cbClient = new JComboBox<>();
    cbDrill = new JComboBox<>();
    init();
  }

  private void init() {
    try {
      for (Client c : clientDAO.findAll())
        cbClient.addItem(c);
      for (DrillingType d : drillingDAO.findAll())
        cbDrill.addItem(d);
    } catch (SQLException ex) {
      ex.printStackTrace();
    }

    JPanel p = new JPanel(new GridLayout(4, 2, 5, 5));
    p.add(new JLabel("Client: "));
    p.add(cbClient);
    p.add(new JLabel("Drilling Type: "));
    p.add(cbDrill);
    p.add(new JLabel("Depth (m): "));
    p.add(tfDepth);

    btnSave.addActionListener(e -> {
      try {
        Client c = (Client) cbClient.getSelectedItem();
        DrillingType d = (DrillingType) cbDrill.getSelectedItem();
        if (c == null || d == null) {
          JOptionPane.showMessageDialog(this, "Select client and drilling type");
          return;
        }

        Transaction tx = new Transaction();
        tx.setClientId(c.getId());
        tx.setDrillingTypeId(d.getId());
        tx.setDepthM(Integer.parseInt(tfDepth.getText().trim()));
        // survey & authority fees based on category
        tx.setSurveyFee(billingService.getSurveyAndAuthorityByCategory(c.getCategory()).get("survey"));
        tx.setLocalAuthorityFee(billingService.getSurveyAndAuthorityByCategory(c.getCategory()).get("authority"));
        transactionDAO.insert(tx);
        JOptionPane.showMessageDialog(this, "Drilling transaction saved. ID: " + tx.getId());
        dispose();
      } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
      }
    });

    add(p, BorderLayout.CENTER);
    add(btnSave, BorderLayout.SOUTH);
  }
}
