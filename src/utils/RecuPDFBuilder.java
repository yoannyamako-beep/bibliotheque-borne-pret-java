package utils;

import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;

import controleur.SystemeBorne;
import modele.Emprunt;
import modele.Exemplaire;
import modele.Usager;

public class RecuPDFBuilder {

    public static void genererRecu(SystemeBorne systemeBorne) throws Exception {

        Emprunt emprunt = systemeBorne.getEmpruntActuel();
        Usager usager = systemeBorne.getUtilisateurActuel();

        if (emprunt == null || usager == null) {
            throw new IllegalStateException("Aucun emprunt en cours.");
        }

        // Dossier de sortie
        File dossier = new File("docs/recus");
        if (!dossier.exists()) {
            dossier.mkdirs();
        }

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

        String timestamp = LocalDateTime.now().format(formatter);

        String nomFichier = "recu_" 
                + usager.getNumCompte() 
                + "_" 
                + timestamp 
                + ".pdf";

        File fichier = new File(dossier, nomFichier);

        // Création du PDF
        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream(fichier));
        document.open();

        Font titreFont = new Font(Font.HELVETICA, 16, Font.BOLD);
        Font normalFont = new Font(Font.HELVETICA, 11);

        Paragraph titre = new Paragraph("REÇU DE PRÊT – BORNE LIBRE-SERVICE", titreFont);
        titre.setAlignment(Element.ALIGN_CENTER);
        document.add(titre);

        document.add(new Paragraph(" "));
        document.add(
        	    new Paragraph(
        	        "Usager : " + usager.getNom() + " (" + usager.getNumCompte() + ")",
        	        normalFont
        	    )
        	);

        document.add(new Paragraph("Date d'emprunt : " + emprunt.getDateEmprunt(), normalFont));
        document.add(new Paragraph("Date de retour : " + emprunt.getDateRetour(), normalFont));

        document.add(new Paragraph(" "));
        document.add(new Paragraph("Documents empruntés :", normalFont));

        for (Exemplaire ex : emprunt.getExemplaires()) {
            document.add(
                new Paragraph(
                    "- " + ex.getLivre().getTitre()
                    + " (RFID " + ex.getRFID() + ")",
                    normalFont
                )
            );
        }

        document.add(new Paragraph(" "));
        document.add(new Paragraph("Merci d'avoir utilisé la borne de prêt.", normalFont));

        document.close();
    }
}
