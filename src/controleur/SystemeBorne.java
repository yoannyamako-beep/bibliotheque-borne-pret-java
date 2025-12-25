package controleur;

import java.util.Iterator;

import dao.EmpruntDAO;
import dao.ExemplaireDAO;
import dao.UsagerDAO;
import modele.Emprunt;
import modele.Exemplaire;
import modele.Usager;

public class SystemeBorne {
	private final UsagerDAO usagerDAO;
	private final ExemplaireDAO exemplaireDAO;
	private final EmpruntDAO empruntDAO;
	
	private Usager utilisateurActuel;
	private Emprunt empruntActuel;

	
	
	public SystemeBorne() {
		this.usagerDAO = new UsagerDAO();
		this.exemplaireDAO = new ExemplaireDAO();
		this.empruntDAO = new EmpruntDAO();
	}

    // Vérifie les identifiants d’un usager et initialise un nouvel emprunt si valides.
	public boolean validerIdentifiants(String numCompte, int nip) {
		try {
			utilisateurActuel = usagerDAO.trouverUsager(numCompte);
			
			if(utilisateurActuel != null && utilisateurActuel.getNip() == nip) {
				this.empruntActuel = new Emprunt();
				return true;
			}
			
		} catch (Exception e) { 
			System.out.println("Erreur lors de la validation des identifiants : " + e.getMessage());
        }
		
		return false;
	}
	
	// Tente de scanner un exemplaire via RFID
	// Vérifie existence, disponibilité et doublon
	
	public Exemplaire scannerExemplaire(int codeRFID) {
		try {
			
			if(empruntActuel == null) {
				System.out.println("Aucun emprunt en cours. Veuillez vous identifier.");
				return null;
			}
			
			Exemplaire exemplaire = exemplaireDAO.trouverExemplaireParRFID(codeRFID);
			
			if(exemplaire == null) {
				System.out.println("Exemplaire introuvable.");
				return null;
			}
			
			if(!exemplaire.getDisponible()) {
				System.out.println("Exemplaire déjè emprunté.");
				return null;
			}
			
			for(Exemplaire ex: empruntActuel.getExemplaires()) {
				if(ex.getRFID() == codeRFID) {
					System.out.println("Cet exemplaire est déjà dans votre panier.");
					return null;
				}
			}
		
			empruntActuel.ajouterExemplaire(exemplaire);
			return exemplaire;
			
		} catch (Exception e) { 
			System.out.println("Erreur los du scan : " + e.getMessage());
            return null;
        }
		
	}
	
	// Retire un exemplaire du panier d'emprunt
	
	public boolean supprimerExemplaireDuPanier(int codeRFID) {
		
		if(empruntActuel == null) return false;
		
		Iterator<Exemplaire> it = empruntActuel.getExemplaires().iterator();
		
		while(it.hasNext()) {
			Exemplaire ex = it.next();
			if(ex.getRFID() == codeRFID) {
				it.remove();
				return true;
			}
		}
		return false;
	}
	
	// Fanalise l'emprunt : calcule la date de retour, marque les exemplaires,
	// et met à jour la Base de Données et sauvegarde l'emprunt
	
	public boolean terminerEmprunt() {
		if(utilisateurActuel == null) {
			System.out.println("Aucun utilisateur connecté.");
			return false;
		}
		
		if(empruntActuel == null) {
			System.out.println("Aucun emprunt initialisé.");	
			return false;
		}
		
		if(empruntActuel.getNbrExemplaires() == 0) {
			System.out.println("Aucun exemplaire scanné.");
			return false;
		}
			
		empruntActuel.calculDateRetour();
		
		for(Exemplaire ex : empruntActuel.getExemplaires()) {
			ex.marquerEmprunte();
			exemplaireDAO.mettreAJour(ex);
		}
		
		utilisateurActuel.ajouterEmprunt(empruntActuel);
		empruntDAO.sauvegarder(empruntActuel, utilisateurActuel);
		
		return true;
		
	}
	
	// Génère un récapitulatif propre de l'emprunt
	
	public String getRecapitulatif() {
		
		if (empruntActuel == null) return "Aucun emprunt en cours.";
		
		StringBuilder sb = new StringBuilder();
		sb.append("Usager : ")
		  .append(utilisateurActuel.getNom())
		  .append(" (")
		  .append(utilisateurActuel.getNumCompte())
		  .append(")\n\n");
		sb.append("===== RÉCAPITULATIF =====\n");
		sb.append(empruntActuel.getNbrExemplaires()).append(" exemplaire(s) emprunté(s).\n");
		sb.append("Retour avant : ").append(empruntActuel.getDateRetour()).append("\n\n");
		sb.append("Titres :\n");
		
		for(Exemplaire ex : empruntActuel.getExemplaires()) {
			sb.append("- ").append(ex.getLivre().getTitre())
			  .append(" (RFID ").append(ex.getRFID()).append(")\n");
		}
		
		sb.append("=========================");
		return sb.toString();
	}
	
	public Emprunt getEmpruntActuel() {
	    return empruntActuel;
	}

	public Usager getUtilisateurActuel() {
	    return utilisateurActuel;
	}

	
	public void reinitialiser() {
		utilisateurActuel = null;
		empruntActuel = null;
	}
	
	public boolean estConnecte() {
	    return utilisateurActuel != null;
	}

	public boolean panierNonVide() {
	    return empruntActuel != null && empruntActuel.getNbrExemplaires() > 0;
	}

	
}
