package modele;

import java.util.List;
import java.util.ArrayList;

public class Usager {
	private String numCompte;
	private int nip;
	private List<Emprunt> emprunts;
	private String nom;
	
	
	public Usager(String numCompte, int nip, String nom) {
		this.numCompte = numCompte;
		this.nip = nip;
		this.emprunts = new ArrayList<>();
		this.nom = nom;
	}



	public String getNumCompte() {
		return numCompte;
	}



	public int getNip() {
		return nip;
	}


    public String getNom() {
    	return nom;
    }


	public List<Emprunt> getEmprunts() {
		return emprunts;
	}
	
	
	public int getNbrEmprunts() {
		return emprunts.size();
	}

	
	public void ajouterEmprunt(Emprunt em) {
		emprunts.add(em);
	}



	@Override
	public String toString() {
		return "Bienvenue " + numCompte;
	}
	
	
	
}
