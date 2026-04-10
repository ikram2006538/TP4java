package tp4;

public class ComptePremium  extends Compte{

	private double plafondRetrait ;
	
	public ComptePremium(String numero, String titulaire, double solde, double plafondRetrait) {
		super(numero, titulaire, solde);
		// TODO Auto-generated constructor stub
		this.plafondRetrait= plafondRetrait ;
	}
	
	public void retirer(double montant) {
        if (montant > plafondRetrait) {
            System.out.println(" retrait refusé.");
        } 
        if (montant <= solde) {
            solde = solde - montant;
        }
    }
}
