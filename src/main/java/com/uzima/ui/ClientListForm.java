package com.uzima.ui;

import com.uzima.dao.ClientDAO;
import com.uzima.models.Client;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class ClientListForm extends JFrame {

  private JTable table;
  private DefaultTableModel model;

  public ClientListForm() {
    setTitle("All Clients - Uzima Borehole System");
    setSize(900, 500);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setLayout(new BorderLayout());
    setIconImage(
        CentralUI.createIcon(ClientListForm.class.getResource("images/logo.jpg"), 100, 100).getImage());

    model = new DefaultTableModel(new Object[] {
        "id", "name", "category", "address", "phone", "borehole_location",
    }, 0);

    table = new JTable(model);
    table.setRowHeight(24);
    // table.setBackground(new Color(0x003546));
    table.setFont(new Font("MV Boli", Font.ITALIC, 10));
    table.setForeground(Color.BLACK);

    JScrollPane temp = new JScrollPane(table);
    temp.getViewport().setBackground(Color.LIGHT_GRAY);
    add(temp, BorderLayout.CENTER);

    JButton btnRefresh = new JButton("Refresh");
    btnRefresh.setBackground(new Color(0xC0DEE5));
    btnRefresh.setForeground(Color.BLACK);
    btnRefresh.setFont(new Font("MV Boli", Font.BOLD, 11));
    btnRefresh.setFocusable(false);
    btnRefresh.setBorder(BorderFactory.createEtchedBorder());

    btnRefresh.addActionListener(e -> loadClients());

    JPanel bottomPanel = new JPanel();
    bottomPanel.setBackground(new Color(0xC0DEE5));
    bottomPanel.add(btnRefresh);

    add(bottomPanel, BorderLayout.SOUTH);

    loadClients();
  }

  private void loadClients() {
    model.setRowCount(0); // clear existing rows

    ClientDAO dao = new ClientDAO();
    try {
      List<Client> clients = dao.findAll();

      for (Client c : clients) {
        model.addRow(new Object[] {
            c.getId(),
            c.getName(),
            c.getCategory(),
            c.getAddress(),
            c.getPhone(),
            c.getBoreholeLocation(),
        });
      }
    } catch (SQLException ex) {
      ex.printStackTrace();
      JOptionPane.showMessageDialog(this, "Error loading Clients" + ex.getMessage());
    }
  }
}
