public class TestCompte {
    public static void main(String[] args) {
        try {
            // Test de la classe Compte
            System.out.println("=== Test de la classe Compte ===");
            Compte compte1 = new Compte(1, "Jean Dupont", 1000.0);
            System.out.println(compte1);

            // Test du dépôt
            compte1.deposer(500);
            System.out.println("Après dépôt de 500: " + compte1.getSolde());

            // Test du retrait
            compte1.retirer(200);
            System.out.println("Après retrait de 200: " + compte1.getSolde());

            System.out.println("\n=== Test de la classe CompteEpargne ===");
            CompteEpargne compteEpargne = new CompteEpargne(2, "Marie Martin", 2000.0, 3.5);
            System.out.println(compteEpargne);

            // Test du calcul d'intérêts
            double interets = compteEpargne.calculerInterets();
            System.out.println("Intérêts calculés: " + interets);

            // Test de l'application d'intérêts
            compteEpargne.appliquerInterets();
            System.out.println("Après application des intérêts: " + compteEpargne.getSolde());
            System.out.println(compteEpargne);

            System.out.println("\n=== Test des exceptions ===");
            // Test d'une exception
            try {
                compte1.retirer(5000);
            } catch (MontantNonValideException e) {
                System.out.println("Erreur: " + e.getMessage());
            }

            try {
                compte1.deposer(-100);
            } catch (MontantNonValideException e) {
                System.out.println("Erreur: " + e.getMessage());
            }

        } catch (MontantNonValideException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }
}
