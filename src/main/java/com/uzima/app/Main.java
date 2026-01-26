package com.uzima.app;

import javax.swing.SwingUtilities;

import com.uzima.ui.CentralUI;

/**
 * This is the entry point of the program execution for the uzima project
 *
 * <p>
 * The main method utilizes swing utilities to prepare for the launch of the
 * centralUI and all the components
 * <p>
 * 
 * @author Kelly Kariuki
 * 
 */

public class Main {

  // main method
  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
      final CentralUI ui = new CentralUI();
      ui.setVisible(true);
    });

  }
}
