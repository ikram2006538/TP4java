package tp4;

public class CompteCourant extends Compte{


	private double decouvertAutorise ;
	
	
	public CompteCourant (double decouvertAutorise ,String numero , String titulaire , double solde) {
	
    super(numero,titulaire,solde) ;
	this.decouvertAutorise = decouvertAutorise ;
	
	}
	
	public void retirer(double montant) {
        if (solde - montant >= -decouvertAutorise) {
        	solde = solde - montant;
        	} else {
            System.out.println("Découvert dépassé, retrait refusé.");
        }
    }
		
	public void afficher() {
		super.afficher();
		System.out.println("Découvert autorisé : " + decouvertAutorise) ;
	}
}
