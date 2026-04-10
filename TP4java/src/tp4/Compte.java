package tp4;

public class Compte {

	protected String numero ;
	protected String titulaire ;
	protected double solde ;
	
	public Compte (String numero , String titulaire , double solde) {
	
		this.numero=numero ;
		this.titulaire =titulaire;
		this.solde =solde;
	}
	
	public void deposer( double montant) {
		solde += montant;
		}
	public void retirer(double montant) {
	    if (solde >= montant) {
	        solde = solde - montant;
	        System.out.println("Retrait de " + montant + " effectué.");
	    } else {
	        System.out.println("Solde insuffisant !");
	    }
	}
	public void afficher() {
		System.out.println("Numero: numero ,Titulaire: titulaire , Solde: solde") ;
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
