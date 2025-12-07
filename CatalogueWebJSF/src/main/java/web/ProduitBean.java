package web;

import metier.ICatalogueLocal;
import entities.Produit;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named("produitBean")
@SessionScoped
public class ProduitBean implements Serializable {

    @EJB
    private ICatalogueLocal metier;

    private Produit produit = new Produit();

    // --- Actions ---

    public List<Produit> getProduits() {
        return metier.getAllProduits();
    }

    public String ajouter() {
        metier.addProduit(produit);
        produit = new Produit();
        return "listeProduits?faces-redirect=true";
    }

    public String supprimer(Long id) {
        metier.removeProduit(id);
        return "listeProduits?faces-redirect=true";
    }


    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
    }
}


