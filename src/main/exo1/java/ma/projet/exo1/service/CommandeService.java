package ma.projet.exo1.service;

import ma.projet.exo1.classes.Commande;
import ma.projet.exo1.dao.IDao;
import ma.projet.exo1.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommandeService implements IDao<Commande> {

    @Override
    public void create(Commande c) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.save(c);
        t.commit();
        s.close();
    }

    @Override
    public void update(Commande c) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.update(c);
        t.commit();
        s.close();
    }

    @Override
    public void delete(Commande c) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.delete(c);
        t.commit();
        s.close();
    }

    @Override
    public Commande getById(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Commande c = s.get(Commande.class, id);
        s.close();
        return c;
    }

    @Override
    public List<Commande> getAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Commande> commandes = s.createQuery("from Commande", Commande.class).list();
        s.close();
        return commandes;
    }

}
