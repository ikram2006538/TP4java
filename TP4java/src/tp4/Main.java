package tp4;

public class Main {
 public static void main (String [] args ) {
	 
	 Compte[] comptes = new Compte[4];

     comptes[0] = new CompteCourant(1000, "ikram", "CC001", 500);
     comptes[1] = new CompteEpargne("CC002", "kawtar", 2000, 300);
     comptes[2] = new ComptePremium("CC003", "aya", 3000, 100);
     comptes[3] = new CompteCourant(4000, "houda", "CC004", 200);

     for (int i = 0; i < comptes.length; i++) {
         comptes[i].deposer(200);
         comptes[i].retirer(100);
         comptes[i].afficher();
         System.out.println("----------");
     }

     System.out.println("les comptes epargne :");
     for (int i = 0; i < comptes.length; i++) {
         if (comptes[i] instanceof CompteEpargne) {
             comptes[i].afficher();
         }
     }
 }	 
 }

