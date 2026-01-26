package com.uzima.ui;

import com.uzima.reports.ReportGenerator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.net.URL;
import java.sql.SQLException;

/**
 * Central Ui component entry point for access to other UI components
 *
 * <p>
 * Has a layout of all the services provided by Uzima Company, all of them are
 * basic links to Ui forms
 * </p>
 * <p>
 * Services provided are
 * <ul>
 * <li>Client Registration</li>
 * <li>Drilling Services</li>
 * <li>Pump Installation</li>
 * <li>Plumbing</li>
 * </ul>
 * </p>
 *
 * <p>
 * Other Ui components are internal for administration
 * <p>
 * <ul>
 * <li>Summary or Invoice</li>
 * <li>Reports</li>
 * </ul>
 *
 * @author Kelly
 */

public class CentralUI extends JFrame {
  // initialize the clients sql client

  // initialize billing services
  private int width = 220;
  private int height = 220;

  public CentralUI() {
    super("Uzima Borehole Services -Dashboard");
    // setSize(400, 400);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    // setLocationRelativeTo(null);
    setIconImage(createIcon(CentralUI.class.getResource("images/logo.jpg"), width, height).getImage());
    initUI();
    pack();
  }

  /** Launches the basic UI */

  private void initUI() {

    JPanel panel = new JPanel(new GridLayout(3, 3, 10, 10));

    JButton btnClient = new JButton("Client Registration");
    // style
    btnClient.setForeground(Color.BLACK);
    btnClient.setBackground(Color.WHITE);
    btnClient.setIcon(createIcon(CentralUI.class.getResource("images/client.jpg"), width, height));
    btnClient.setHorizontalTextPosition(JButton.CENTER);
    btnClient.setVerticalTextPosition(JButton.BOTTOM);
    btnClient.setFont(new Font("MV Boli", Font.BOLD, 12));
    btnClient.setIconTextGap(-15);

    JButton btnDrill = new JButton("Drilling Service");
    btnDrill.setForeground(Color.BLACK);
    btnDrill.setBackground(Color.WHITE);
    btnDrill.setIcon(createIcon(CentralUI.class.getResource("images/drill.jpg"), width, height));
    btnDrill.setVerticalTextPosition(JButton.BOTTOM);
    btnDrill.setHorizontalTextPosition(JButton.CENTER);
    btnDrill.setFont(new Font("MV Boli", Font.BOLD, 12));
    btnDrill.setIconTextGap(-15);

    JButton btnPump = new JButton("Pump Installation");
    btnPump.setForeground(Color.BLACK);
    btnPump.setBackground(Color.WHITE);
    btnPump.setIcon(createIcon(CentralUI.class.getResource("images/pump.jpg"), width, height));
    btnPump.setVerticalTextPosition(JButton.BOTTOM);
    btnPump.setHorizontalTextPosition(JButton.CENTER);
    btnPump.setFont(new Font("MV Boli", Font.BOLD, 12));
    btnPump.setIconTextGap(-15);

    JButton btnPlumbing = new JButton("Plumbing");
    btnPlumbing.setForeground(Color.BLACK);
    btnPlumbing.setBackground(Color.WHITE);
    btnPlumbing.setIcon(createIcon(CentralUI.class.getResource("images/plumbing.jpg"), width, height));
    btnPlumbing.setVerticalTextPosition(JButton.BOTTOM);
    btnPlumbing.setHorizontalTextPosition(JButton.CENTER);
    btnPlumbing.setFont(new Font("MV Boli", Font.BOLD, 12));
    btnPlumbing.setIconTextGap(-10);

    JButton btnInvoice = new JButton("Invoice Sales");
    btnInvoice.setForeground(Color.BLACK);
    btnInvoice.setBackground(Color.WHITE);
    btnInvoice.setIcon(createIcon(CentralUI.class.getResource("images/invoice.jpg"), width, height));
    btnInvoice.setVerticalTextPosition(JButton.BOTTOM);
    btnInvoice.setHorizontalTextPosition(JButton.CENTER);
    btnInvoice.setFont(new Font("MV Boli", Font.BOLD, 12));
    btnInvoice.setIconTextGap(-15);

    JButton btnReports = new JButton("Reports");
    btnReports.setForeground(Color.BLACK);
    btnReports.setBackground(new Color(255, 255, 255));
    btnReports.setPreferredSize(new Dimension(50, 50));

    JButton btnClients = new JButton("View Clients");
    btnClients.setForeground(Color.BLACK);
    btnClients.setBackground(Color.WHITE);
    btnClients.setIcon(createIcon(CentralUI.class.getResource("images/clientr.jpg"), width, height));
    btnClients.setVerticalTextPosition(JButton.BOTTOM);
    btnClients.setHorizontalTextPosition(JButton.CENTER);
    btnClients.setFont(new Font("MV Boli", Font.BOLD, 12));
    btnClients.setIconTextGap(-15);

    btnClient.addActionListener((ActionEvent e) -> new ClientForm(this).setVisible(true));
    btnDrill.addActionListener((ActionEvent e) -> new DrillingForm(this).setVisible(true));
    btnPump.addActionListener((ActionEvent e) -> new PumpForm(this).setVisible(true));
    btnPlumbing.addActionListener((ActionEvent e) -> new PlumbingForm(this).setVisible(true));
    btnInvoice.addActionListener((ActionEvent e) -> new InvoiceForm(this).setVisible(true));
    btnReports.addActionListener((ActionEvent e) -> {
      try {
        new ReportGenerator(this).showReports();
      } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error generating report: " + ex.getMessage());
      }

    });

    btnClients.addActionListener(e -> {
      new ClientListForm().setVisible(true);
    });

    panel.add(btnClients);
    panel.add(btnClient);
    panel.add(btnDrill);
    panel.add(btnPump);
    panel.add(btnPlumbing);
    panel.add(btnInvoice);
    JButton btnDummy = new JButton();
    btnDummy.setVisible(false);
    panel.add(btnDummy);

    JButton btnDummy2 = new JButton();
    btnDummy2.setVisible(false);
    panel.add(btnDummy2);
    // make the report button smaller
    JPanel temp = new JPanel();
    temp.setLayout(new BorderLayout());
    temp.add(btnReports, BorderLayout.NORTH);
    temp.setBackground(new Color(0xC0DEE5));
    panel.add(temp);

    // panel.setOpaque(false);
    panel.setBackground(new Color(0xC0DEE5));

    // try making a background image

    add(panel, BorderLayout.CENTER);
  }

  public static ImageIcon createIcon(URL url, int width, int height) {
    ImageIcon icon = new ImageIcon(url);
    Image img = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
    return new ImageIcon(img);
  }
}
