public class App {
    public static void main(String[] args) throws Exception {
        Magasin magasin = new Magasin();

        Client alice = new Client("Alice");
        Client bob = new Client("Bob");

        magasin.AjouterAbonne("PS5", alice);
        magasin.AjouterAbonne("PS5", bob);
        magasin.AjouterAbonne("Nintendo Switch", alice);

        Produit ps5 = new Produit("PS5", 549.99, 0);
        Produit nintendoSwitch = new Produit("Nintendo Switch", 299.99, 2);

        magasin.AjouterProduit(ps5);
        magasin.AjouterProduit(nintendoSwitch);

        // System.out.println("--- Reapprovisionnement PS5 ---");
        // magasin.ApprovisionnerProduit("PS5", 10);

        // System.out.println("--- Reapprovisionnement Nintendo Switch ---");
        // magasin.ApprovisionnerProduit("Nintendo Switch", 5);

        // System.out.println("--- Nouveau stock PS5 (pas de nouvelle notification) ---");
        // magasin.ApprovisionnerProduit("PS5", 5);
    }
}
