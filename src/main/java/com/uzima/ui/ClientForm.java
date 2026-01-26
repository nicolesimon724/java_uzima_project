package com.uzima.ui;

import com.uzima.dao.ClientDAO;
import com.uzima.models.Client;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

/**
 * Client Registration Form
 * 
 * <p>
 * Provides Gui functionality to Client.java, which is a mutable class to store
 * data from ClientDAO
 * </p>
 * <p>
 * DAO is a data access object for ease in accessing database values
 * <p>
 *
 * @author Kelly
 */

public class ClientForm extends JDialog {

  private JTextField tfName = new JTextField();
  private JComboBox<String> cbCategory = new JComboBox<>(new String[] { "Domestic", "Commercial", "Industrial" });
  private JTextField tfAddress = new JTextField();
  private JTextField tfPhone = new JTextField();
  private JTextField tfLocation = new JTextField();
  private ClientDAO dao = new ClientDAO(); // return list

  public ClientForm(JFrame owner) {
    super(owner, "Client Registration", true);
    setSize(400, 400);
    setLocationRelativeTo(owner);
    initUI();

  }

  /** Data encapsulation, this method initializes the UI */
  private void initUI() {
    setLayout(new BorderLayout());
    JPanel p = new JPanel(new GridLayout(6, 2, 5, 5));
    p.add(new JLabel("Name: "));
    tfName.setFont(new Font("MV Boli", Font.ITALIC, 15));
    p.add(tfName);

    p.add(new JLabel("Category: "));
    cbCategory.setFont(new Font("MV Boli", Font.PLAIN, 15));
    cbCategory.setForeground(Color.BLACK);
    cbCategory.setBackground(Color.WHITE);
    p.add(cbCategory);

    p.add(new JLabel("Address: "));
    tfAddress.setFont(new Font("MV Boli", Font.ITALIC, 15));
    p.add(tfAddress);

    p.add(new JLabel("Phone: "));
    tfPhone.setFont(new Font("MV Boli", Font.ITALIC, 15));
    p.add(tfPhone);

    p.add(new JLabel("Borehole Location: "));
    tfLocation.setFont(new Font("MV Boli", Font.ITALIC, 15));
    p.add(tfLocation);

    p.setBackground(Color.WHITE);
    JButton btnSave = new JButton("Save");

    btnSave.setBackground(new Color(0xC0DEE5));
    btnSave.setForeground(Color.BLACK);

    btnSave.addActionListener(e -> {
      try {
        Client c = new Client();
        c.setName(tfName.getText().trim());
        c.setCategory(cbCategory.getSelectedItem().toString());
        c.setAddress(tfAddress.getText().trim());
        c.setPhone(tfPhone.getText().trim());
        c.setBoreholeLocation(tfLocation.getText().trim());
        dao.insert(c);
        JOptionPane.showMessageDialog(this, "Saved Client with ID: " + c.getId());
        dispose();
      } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error Saving Client: " + ex.getMessage());
      }
    });

    add(p, BorderLayout.CENTER);
    add(btnSave, BorderLayout.SOUTH);

  }
}
