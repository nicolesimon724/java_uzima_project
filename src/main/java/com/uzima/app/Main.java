package com.uzima.app;

import com.uzima.ui.CentralUI;
import javax.swing.SwingUtilities;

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
      CentralUI ui = new CentralUI();
      ui.setVisible(true);
    });

  }
}
