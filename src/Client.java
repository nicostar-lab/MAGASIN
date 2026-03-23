public class Client implements Observer{

    private String nom;

    public Client(String nom) {
        this.nom = nom;
    }

    @Override
    public void Notifier(Produit produit) {
        System.out.println("Notification pour " + nom + " : le produit '" + produit.getNom()
                + "' est de nouveau en stock.");
    }

}
