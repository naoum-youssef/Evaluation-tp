package ma.projet.exo1.service;

import ma.projet.exo1.classes.LigneCommandeProduit;
import ma.projet.exo1.classes.Produit;
import ma.projet.exo1.dao.IDao;
import ma.projet.exo1.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProduitService implements IDao<Produit> {

    @Override
    public void create(Produit p) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.save(p);
        t.commit();
        s.close();
    }

    @Override
    public void update(Produit p) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.update(p);
        t.commit();
        s.close();
    }

    @Override
    public void delete(Produit p) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.delete(p);
        t.commit();
        s.close();
    }

    @Override
    public Produit getById(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Produit p = s.get(Produit.class, id);
        s.close();
        return p;
    }

    @Override
    public List<Produit> getAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Produit> produits = s.createQuery("from Produit", Produit.class).list();
        s.close();
        return produits;
    }

    public List<LigneCommandeProduit> getProduitsByCommande(int idCommande) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<LigneCommandeProduit> lignes = session.createQuery(
                        "from LigneCommandeProduit l where l.commande.id = :idCommande",
                        LigneCommandeProduit.class)
                .setParameter("idCommande", idCommande)
                .list();
        session.close();
        return lignes;
    }

}
