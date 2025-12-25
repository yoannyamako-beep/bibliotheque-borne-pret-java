package modele;

public class Livre {
	private int idLivre;
	private String titre;
	private String auteur;
	private String edition;
	private String dateParution;
	private int nombrePages;
	
	
	public Livre(int idLivre, String titre, String auteur, String edition, String dateParution, int nombrePages) {
		this.idLivre = idLivre;
		this.titre = titre;
		this.auteur = auteur;
		this.edition = edition;
		this.dateParution = dateParution;
		this.nombrePages = nombrePages;
	}
	
	
	public int getIdLivre() {
		return idLivre;
	}


	public void setIdLivre(int idLivre) {
		this.idLivre = idLivre;
	}


	public String getTitre() {
		return titre;
	}
	public void setTitre(String titre) {
		this.titre = titre;
	}
	
	
	public String getAuteur() {
		return auteur;
	}
	public void setAuteur(String auteur) {
		this.auteur = auteur;
	}
	
	
	public String getEdition() {
		return edition;
	}
	public void setEdition(String edition) {
		this.edition = edition;
	}	
	
	public String getDateParution() {
		return dateParution;
	}
	public void setDateParution(String dateParution) {
		this.dateParution = dateParution;
	}
	
	
	public int getNombrePages() {
		return nombrePages;
	}
	public void setNombrePages(int nombrePages) {
		this.nombrePages = nombrePages;
	}


	@Override
	public String toString() {
		return titre + " de " + auteur + " (" + edition + "), " + dateParution  + " " + nombrePages + " pages";
	}
	
	
	
}
