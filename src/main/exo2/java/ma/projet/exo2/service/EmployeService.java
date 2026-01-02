package ma.projet.exo2.service;

import ma.projet.exo2.classes.Employe;
import ma.projet.exo2.dao.IDao;
import ma.projet.exo2.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeService implements IDao<Employe> {

    @Override
    public Employe save(Employe e) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction t = session.beginTransaction();
        session.save(e);
        t.commit();
        session.close();
        return e;
    }

    @Override
    public Employe update(Employe e) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction t = session.beginTransaction();
        session.update(e);
        t.commit();
        session.close();
        return e;
    }

    @Override
    public void delete(Employe e) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction t = session.beginTransaction();
        session.delete(e);
        t.commit();
        session.close();
    }

    @Override
    public Employe findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Employe e = session.get(Employe.class, id);
        session.close();
        return e;
    }

    @Override
    public List<Employe> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Employe> employes = session.createQuery("from Employe", Employe.class).list();
        session.close();
        return employes;
    }
}
