package ma.projet.exo2.service;

import ma.projet.exo2.classes.EmployeTache;
import ma.projet.exo2.dao.IDao;
import ma.projet.exo2.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeTacheService implements IDao<EmployeTache> {

    @Override
    public EmployeTache save(EmployeTache et) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(et);
        tx.commit();
        session.close();
        return et;
    }

    @Override
    public EmployeTache update(EmployeTache et) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(et);
        tx.commit();
        session.close();
        return et;
    }

    @Override
    public void delete(EmployeTache et) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.delete(et);
        tx.commit();
        session.close();
    }

    @Override
    public EmployeTache findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        EmployeTache et = session.get(EmployeTache.class, id);
        session.close();
        return et;
    }

    @Override
    public List<EmployeTache> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<EmployeTache> list = session.createQuery("from EmployeTache", EmployeTache.class).list();
        session.close();
        return list;
    }

    // 🔹 Liste des tâches d’un employé (avec dates réelles)
    public List<EmployeTache> listerTachesParEmploye(Long employeId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<EmployeTache> taches = session.createQuery(
                        "from EmployeTache et where et.employe.id = :id", EmployeTache.class)
                .setParameter("id", employeId)
                .list();
        session.close();
        return taches;
    }

    // 🔹 Liste des tâches d’un projet (avec dates réelles)
    public List<EmployeTache> listerTachesParProjet(Long projetId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<EmployeTache> taches = session.createQuery(
                        "from EmployeTache et where et.tache.projet.id = :id", EmployeTache.class)
                .setParameter("id", projetId)
                .list();
        session.close();
        return taches;
    }
}

