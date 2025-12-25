package ui.frames;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import controleur.SystemeBorne;
import utils.RecuPDFBuilder;

public class RecapitulatifFrame extends JFrame {

    private final SystemeBorne systemeBorne;

    public RecapitulatifFrame(SystemeBorne systemeBorne) {
        this.systemeBorne = systemeBorne;

        setTitle("Borne de prêt - Récapitulatif");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initUI();
    }

    private void initUI() {

        // ===== Zone de texte : récapitulatif =====
        JTextArea txtRecap = new JTextArea();
        txtRecap.setEditable(false);
        txtRecap.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtRecap.setText(systemeBorne.getRecapitulatif());

        JScrollPane scrollPane = new JScrollPane(txtRecap);

        // ===== Boutons =====
        JPanel panelButtons = new JPanel();

        JButton btnPDF = new JButton("Imprimer le reçu (PDF)");
        btnPDF.addActionListener(e -> genererPDF());

        JButton btnNouveau = new JButton("Nouvel emprunt");
        btnNouveau.addActionListener(e -> nouvelEmprunt());

        panelButtons.add(btnPDF);
        panelButtons.add(btnNouveau);

        add(scrollPane, BorderLayout.CENTER);
        add(panelButtons, BorderLayout.SOUTH);
    }

    private void genererPDF() {

        String[] options = {
            "Reçu imprimé (PDF)",
            "Pas de reçu"
        };

        int choix = JOptionPane.showOptionDialog(
            this,
            "Quel type de reçu souhaitez-vous ?",
            "Choix du reçu",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]
        );

        if (choix == 0) { // PDF
            try {
                RecuPDFBuilder.genererRecu(systemeBorne);
                JOptionPane.showMessageDialog(
                    this,
                    "Reçu PDF généré avec succès.",
                    "Succès",
                    JOptionPane.INFORMATION_MESSAGE
                );
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                    this,
                    "Erreur lors de la génération du reçu PDF.\n" + e.getMessage(),
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
        // choix == 1 → Pas de reçu → on ne fait rien
    }


    private void nouvelEmprunt() {
        systemeBorne.reinitialiser();
        new LoginFrame(systemeBorne).setVisible(true);
        dispose();
    }
}
