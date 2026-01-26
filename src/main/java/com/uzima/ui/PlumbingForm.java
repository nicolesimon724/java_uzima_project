package com.uzima.ui;

import com.uzima.dao.ClientDAO;
import com.uzima.dao.PlumbingDAO;
import com.uzima.dao.TransactionDAO;
import com.uzima.models.Client;
import com.uzima.models.PlumbingCharge;
import com.uzima.models.Transaction;
import com.uzima.services.BillingService;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.Map;

public class PlumbingForm extends JDialog {
  private JComboBox<Client> cbClient;
  private JComboBox<PlumbingCharge> cbPipe;
  private JTextField tfLength = new JTextField("0");
  private JTextField tfDiameter = new JTextField("1.0");
  private JTextField tfOutlets = new JTextField("0");
  private TransactionDAO transactionDAO = new TransactionDAO();
  private ClientDAO clientDAO = new ClientDAO();
  private PlumbingDAO plumbingDAO = new PlumbingDAO();
  private BillingService billingService = new BillingService();

  public PlumbingForm(JFrame owner) {
    super(owner, "Plumbing Service", true);
    setSize(500, 300);
    setLocationRelativeTo(owner);
    cbClient = new JComboBox<>();
    cbPipe = new JComboBox<>();
    init();
  }

  private void init() {
    try {
      for (Client c : clientDAO.findAll())
        cbClient.addItem(c);
      for (PlumbingCharge p : plumbingDAO.findAll())
        cbPipe.addItem(p);
    } catch (SQLException ex) {
      ex.printStackTrace();
    }

    JPanel p = new JPanel(new GridLayout(6, 2, 5, 5));
    p.add(new JLabel("Client:"));
    p.add(cbClient);
    p.add(new JLabel("Pipe Type:"));
    p.add(cbPipe);
    p.add(new JLabel("Length (m):"));
    p.add(tfLength);
    p.add(new JLabel("Diameter (in):"));
    p.add(tfDiameter);
    p.add(new JLabel("No. of outlets:"));
    p.add(tfOutlets);

    JButton btn = new JButton("Save Plumbing Transaction");
    btn.addActionListener(e -> {
      try {
        Client c = (Client) cbClient.getSelectedItem();
        PlumbingCharge pc = (PlumbingCharge) cbPipe.getSelectedItem();
        if (c == null || pc == null) {
          JOptionPane.showMessageDialog(this, "Select client and pipe type");
          return;
        }
        Transaction tx = new Transaction();
        tx.setClientId(c.getId());
        tx.setPlumbingId(pc.getId());
        tx.setPipeLengthM(Double.parseDouble(tfLength.getText().trim()));
        tx.setPipeDiameterIn(Double.parseDouble(tfDiameter.getText().trim()));
        tx.setOutlets(Integer.parseInt(tfOutlets.getText().trim()));
        Map<String, Double> fees = billingService.getSurveyAndAuthorityByCategory(c.getCategory());
        tx.setSurveyFee(fees.get("survey"));
        tx.setLocalAuthorityFee(fees.get("authority"));
        transactionDAO.insert(tx);
        JOptionPane.showMessageDialog(this, "Plumbing transaction saved. ID: " + tx.getId());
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
