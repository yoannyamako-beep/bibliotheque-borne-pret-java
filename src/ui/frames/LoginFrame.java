package ui.frames;

import ui.frames.EmpruntFrame;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import controleur.SystemeBorne;

public class LoginFrame extends JFrame {

    private final SystemeBorne systemeBorne;

    private JTextField txtCompte;
    private JTextField txtNip;

    public LoginFrame(SystemeBorne systemeBorne) {
        this.systemeBorne = systemeBorne;

        setTitle("Borne de prêt - Identification");
        setSize(400, 200);
        setLocationRelativeTo(null); // centrer
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initUI();
    }

    private void initUI() {

        JPanel panelForm = new JPanel(new GridLayout(2, 2, 10, 10));

        panelForm.add(new JLabel("Numéro de compte :"));
        txtCompte = new JTextField();
        panelForm.add(txtCompte);

        panelForm.add(new JLabel("NIP :"));
        txtNip = new JTextField();
        panelForm.add(txtNip);

        JButton btnLogin = new JButton("S'identifier");
        btnLogin.addActionListener(e -> authentifier());

        JPanel panelBottom = new JPanel();
        panelBottom.add(btnLogin);

        add(panelForm, BorderLayout.CENTER);
        add(panelBottom, BorderLayout.SOUTH);
    }

    private void authentifier() {
        String compte = txtCompte.getText().trim();
        String nipStr = txtNip.getText().trim();

        if (compte.isEmpty() || nipStr.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Veuillez remplir tous les champs.",
                "Erreur",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int nip;
        try {
            nip = Integer.parseInt(nipStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this,
                "Le NIP doit être un nombre.",
                "Erreur",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        boolean ok = systemeBorne.validerIdentifiants(compte, nip);

        if (ok) {
        	String nom = systemeBorne.getUtilisateurActuel().getNom();

        	JOptionPane.showMessageDialog(
        	    this,
        	    "Bienvenue " + nom + " !",
        	    "Succès",
        	    JOptionPane.INFORMATION_MESSAGE
            );

            // TODO : ouvrir EmpruntFrame
            EmpruntFrame frame = new EmpruntFrame(systemeBorne);
            frame.setVisible(true);
            dispose(); // fermer la fenêtre Login
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Identifiants invalides.",
                "Erreur",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
