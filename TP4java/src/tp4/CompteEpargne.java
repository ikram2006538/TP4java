package tp4;

public class CompteEpargne extends Compte{
    private double tauxInteret ;
    
    
    
    public CompteEpargne (String numero , String titulaire , double solde, double tauxInteret) {
    	
    	super(numero,titulaire,solde);
		this.tauxInteret= tauxInteret ;
	}
    
    public void calculerInteret() {
    
    	solde += solde*tauxInteret/100;
    }
   
    public void retirer(double montant) {
        if (montant <= solde) {
        	solde = solde - montant;
        } else {
            System.out.println("Solde  est insuffisant donc le retrait interdit.");
        }
    }
}

