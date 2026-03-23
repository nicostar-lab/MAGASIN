import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Magasin implements Observable {

    private List<Produit> produits = new ArrayList<>();
    private Map<String, List<Observer>> abonnésParProduit = new HashMap<>();

    @Override
    public void AjouterAbonne(String nomProduit, Observer o) {
        List<Observer> abonnés = abonnésParProduit.computeIfAbsent(nomProduit, key -> new ArrayList<>());
        if (!abonnés.contains(o)) {
            abonnés.add(o);
        }
    }

    @Override
    public void SupprimerAbonne(String nomProduit, Observer o) {
        List<Observer> abonnés = abonnésParProduit.get(nomProduit);
        if (abonnés != null) {
            abonnés.remove(o);
            if (abonnés.isEmpty()) {
                abonnésParProduit.remove(nomProduit);
            }
        }
    }

    @Override
    public void NotifierAbonnes(String nomProduit) {
        Produit produit = RechercherProduit(nomProduit);
        if (produit == null) {
            return;
        }

        List<Observer> abonnés = abonnésParProduit.getOrDefault(nomProduit, new ArrayList<>());
        for (Observer o : abonnés) {
            o.Notifier(produit);
        }
    }

    public void AjouterProduit(Produit produit) {
        Produit existant = RechercherProduit(produit.getNom());
        if (existant == null) {
            produits.add(produit);
            if (produit.getQuantite() > 0) {
                NotifierAbonnes(produit.getNom());
            }
            return;
        }

        ApprovisionnerProduit(produit.getNom(), produit.getQuantite());
    }

    public void ApprovisionnerProduit(String nomProduit, int quantiteAjoutee) {
        if (quantiteAjoutee <= 0) {
            return;
        }

        Produit produit = RechercherProduit(nomProduit);
        if (produit == null) {
            produit = new Produit(nomProduit, 0, quantiteAjoutee);
            produits.add(produit);
            NotifierAbonnes(nomProduit);
            return;
        }

        int ancienStock = produit.getQuantite();
        produit.setQuantite(ancienStock + quantiteAjoutee);

        if (ancienStock == 0 && produit.getQuantite() > 0) {
            NotifierAbonnes(nomProduit);
        }
    }

    public Produit RechercherProduit(String nomProduit) {
        for (Produit produit : produits) {
            if (produit.getNom().equalsIgnoreCase(nomProduit)) {
                return produit;
            }
        }
        return null;
    }

}
