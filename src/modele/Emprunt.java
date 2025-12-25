package modele;

import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;


public class Emprunt {
	private int idEmprunt;
	private LocalDate dateEmprunt;
	private LocalDate dateRetour;
	private List<Exemplaire> exemplaires;
	
	
	public Emprunt() {
		LocalDate aujoudhui = LocalDate.now();
		this.dateEmprunt = aujoudhui;
		exemplaires = new ArrayList<>();
	}
	
	
	public int getIdEmprunt() {
		return idEmprunt;
	}


	public void setIdEmprunt(int idEmprunt) {
		this.idEmprunt = idEmprunt;
	}


	public LocalDate getDateEmprunt() {
		return dateEmprunt;
	}


	public LocalDate getDateRetour() {
		return dateRetour;
	}


	public List<Exemplaire> getExemplaires() {
		return exemplaires;
	}
	
	public int getNbrExemplaires() {
		return exemplaires.size();
	}
	
	public void ajouterExemplaire(Exemplaire ex) {
		exemplaires.add(ex);
	}
	
	public void retirerExemplaire(Exemplaire ex) {
		exemplaires.remove(ex);
	}
	
	
	public LocalDate calculDateRetour() {
		
        dateRetour = dateEmprunt.plusMonths(1);
        
		return dateRetour;
	}
	
	@Override
	public String toString() {
		return "Date emprunt: " + dateEmprunt + ", Date retour: " + dateRetour;
	}


}
