package metier;

import entities.Produit;
import jakarta.ejb.Remote;
import java.util.List;

@Remote
public interface ICatalogueRemote {
    public void addProduit(Produit p);
    public List<Produit> getAllProduits();
    public List<Produit> getProduitsParMotCle(String mc);
    public Produit getProduit(Long idP);
    public void removeProduit(Long idP);
    public Produit updateProduit(Produit p);
}

