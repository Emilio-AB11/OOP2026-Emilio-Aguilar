package edu.emilio.aguilar.actividad.gatoGame;

import edu.emilio.aguilar.actividad.gatoGame.ui.GUI;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GUI gui = new GUI();
            gui.setVisible(true);
        });
    }
}
