public interface Observable {
    public void AjouterAbonne(String nomProduit, Observer o);
    public void SupprimerAbonne(String nomProduit, Observer o);
    public void NotifierAbonnes(String nomProduit);

}
