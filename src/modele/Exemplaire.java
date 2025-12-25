package modele;

public class Exemplaire{
	private int rfid;
	private boolean disponible;
	private Livre livre;
	
	
	public Exemplaire(int RFID, boolean disponible, Livre livre) {
		this.rfid = RFID;
		this.disponible = disponible;
		this.livre = livre;
	}


	public int getRFID() {
		return rfid;
	}


	public void setRfid(int rFID) {
		rfid = rFID;
	}


	public boolean getDisponible() {
		return disponible;
	}


	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}


	public Livre getLivre() {
		return livre;
	}


	public void setLivre(Livre livre) {
		this.livre = livre;
	}
	
	
	public boolean estDisponible() {
		return disponible;
	}
	
	public void marquerEmprunte() {
		disponible = false;
	}
	
	public void marquerRetour() {
		disponible = true;
	}


	@Override
	public String toString() {
		return "RFID " + rfid + " -- " + livre.getTitre() + " (" + disponible + ")";
	}
	
	
	
}
