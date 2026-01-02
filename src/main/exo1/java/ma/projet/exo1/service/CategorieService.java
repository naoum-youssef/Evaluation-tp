package ma.projet.exo1.service;

import ma.projet.exo1.classes.Categorie;
import ma.projet.exo1.dao.IDao;
import ma.projet.exo1.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategorieService implements IDao<Categorie> {

    @Override
    public void create(Categorie c) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.save(c);
        t.commit();
        s.close();
    }

    @Override
    public void update(Categorie c) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.update(c);
        t.commit();
        s.close();
    }

    @Override
    public void delete(Categorie c) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.delete(c);
        t.commit();
        s.close();
    }

    @Override
    public Categorie getById(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Categorie c = s.get(Categorie.class, id);
        s.close();
        return c;
    }

    @Override
    public List<Categorie> getAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Categorie> categories = s.createQuery("from Categorie", Categorie.class).list();
        s.close();
        return categories;
    }

}
