package ui.frames;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

import controleur.SystemeBorne;
import modele.Exemplaire;

public class EmpruntFrame extends JFrame {

	private JButton btnRetirer;

    private final SystemeBorne systemeBorne;

    private JTextField txtRFID;
    private DefaultListModel<String> listeModel;
    private JList<String> listeExemplaires;

    public EmpruntFrame(SystemeBorne systemeBorne) {
        this.systemeBorne = systemeBorne;

        setTitle("Borne de prêt - Emprunt");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initUI();
    }

    private void initUI() {

        // ===== Haut : scan RFID =====
        JPanel panelTop = new JPanel(new GridLayout(1, 3, 10, 10));

        panelTop.add(new JLabel("Code RFID :"));
        txtRFID = new JTextField();
        panelTop.add(txtRFID);

        JButton btnScanner = new JButton("Scanner");
        btnScanner.addActionListener(e -> scannerExemplaire());
        panelTop.add(btnScanner);

        // ===== Centre : liste des exemplaires =====
        listeModel = new DefaultListModel<>();
        listeExemplaires = new JList<>(listeModel);

        JScrollPane scrollPane = new JScrollPane(listeExemplaires);

        // ===== Bas : actions =====
        JPanel panelBottom = new JPanel();

        btnRetirer = new JButton("Retirer");
        btnRetirer.addActionListener(e -> retirerExemplaire());
        btnRetirer.setVisible(false); // 👈 caché au départ
        panelBottom.add(btnRetirer);


        JButton btnFinaliser = new JButton("Finaliser l'emprunt");
        btnFinaliser.addActionListener(e -> finaliserEmprunt());
        panelBottom.add(btnFinaliser);

        add(panelTop, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelBottom, BorderLayout.SOUTH);
    }

    private void scannerExemplaire() {
        String rfidStr = txtRFID.getText().trim();

        if (rfidStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez entrer un code RFID.");
            return;
        }

        int rfid;
        try {
            rfid = Integer.parseInt(rfidStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Le RFID doit être un nombre.");
            return;
        }

        Exemplaire ex = systemeBorne.scannerExemplaire(rfid);

        if (ex != null) {
            listeModel.addElement(
                ex.getLivre().getTitre() + " (RFID " + ex.getRFID() + ")"
            );
            txtRFID.setText("");
            
            btnRetirer.setVisible(true); // 👈 AFFICHER le bouton
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Impossible d'ajouter cet exemplaire.",
                "Erreur",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void retirerExemplaire() {
        int index = listeExemplaires.getSelectedIndex();

        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un exemplaire à retirer.");
            return;
        }

        String element = listeModel.getElementAt(index);

        // Extraire le RFID depuis la chaîne
        int debut = element.lastIndexOf("RFID ") + 5;
        int fin = element.lastIndexOf(")");
        int rfid = Integer.parseInt(element.substring(debut, fin));

        boolean ok = systemeBorne.supprimerExemplaireDuPanier(rfid);

        if (ok) {
            listeModel.remove(index);
            
            if (listeModel.isEmpty()) {
                btnRetirer.setVisible(false); // cacher si plus rien
            }
        } else {
            JOptionPane.showMessageDialog(this, "Impossible de retirer l'exemplaire.");
        }
    }

    private void finaliserEmprunt() {

        if (listeModel.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Aucun exemplaire dans le panier.");
            return;
        }

        boolean ok = systemeBorne.terminerEmprunt();

        if (ok) {
            JOptionPane.showMessageDialog(
                this,
                "Emprunt enregistré avec succès.",
                "Succès",
                JOptionPane.INFORMATION_MESSAGE
            );

            // TODO : ouvrir RecapitulatifFrame
            RecapitulatifFrame frame = new RecapitulatifFrame(systemeBorne);
            frame.setVisible(true);   // 👈 LIGNE CRUCIALE
            dispose();                // fermer EmpruntFrame

        } else {
            JOptionPane.showMessageDialog(
                this,
                "Erreur lors de la finalisation de l'emprunt.",
                "Erreur",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
