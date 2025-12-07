package metier;


import entities.Produit;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

@Stateless(name="CAT")
public class CatalogueEJBImpl implements ICatalogueRemote,ICatalogueLocal {

    @PersistenceContext(unitName="UP_CATALOGUE")
    private EntityManager em;



    @Override
    public void addProduit(Produit p) {
        em.persist(p);
    }

    @Override
    public List<Produit> getAllProduits() {
        return em.createQuery("select p from Produit p", Produit.class).getResultList();
    }

    @Override
    public List<Produit> getProduitsParMotCle(String mc) {
        return em.createQuery("select p from Produit p where p.nomProduit like :mc", Produit.class)
                .setParameter("mc", "%" + mc + "%")
                .getResultList();
    }

    @Override
    public Produit getProduit(Long idP) {
        return em.find(Produit.class, idP);
    }

    @Override
    public void removeProduit(Long idP) {
        Produit p = em.find(Produit.class, idP);
        if (p!=null){
            em.remove(p);
        }
    }

    @Override
    public Produit updateProduit(Produit p) {
        return em.merge(p);
    }
}