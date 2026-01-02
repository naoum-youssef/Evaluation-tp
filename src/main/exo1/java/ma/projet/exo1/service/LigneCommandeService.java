package ma.projet.exo1.service;

import ma.projet.exo1.classes.LigneCommandeProduit;

import ma.projet.exo1.dao.IDao;
import ma.projet.exo1.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LigneCommandeService implements IDao<LigneCommandeProduit> {

    @Override
    public void create(LigneCommandeProduit lcp) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.save(lcp);
        t.commit();
        s.close();
    }

    @Override
    public void update(LigneCommandeProduit c) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.update(c);
        t.commit();
        s.close();
    }

    @Override
    public void delete(LigneCommandeProduit lcp) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.delete(lcp);
        t.commit();
        s.close();
    }

    @Override
    public LigneCommandeProduit getById(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        LigneCommandeProduit lcp = s.get(LigneCommandeProduit.class, id);
        s.close();
        return lcp;
    }

    @Override
    public List<LigneCommandeProduit> getAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<LigneCommandeProduit> ligneCommandeProduits = s.createQuery("from LigneCommandeProduit", LigneCommandeProduit.class).list();
        s.close();
        return ligneCommandeProduits;
    }

}
