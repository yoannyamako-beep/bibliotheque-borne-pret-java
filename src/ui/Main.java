package ui;

import javax.swing.SwingUtilities;

import controleur.SystemeBorne;
import ui.frames.LoginFrame;

public class Main {

    public static void main(String[] args) {
        // Lancement de l'interface Swing sur le bon thread
        SwingUtilities.invokeLater(() -> {

            // Contrôleur central
            SystemeBorne systemeBorne = new SystemeBorne();

            // Première fenêtre : Login
            LoginFrame loginFrame = new LoginFrame(systemeBorne);
            loginFrame.setVisible(true);
        });
    }
}
