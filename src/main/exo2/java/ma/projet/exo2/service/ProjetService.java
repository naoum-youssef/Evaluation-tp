package ma.projet.exo2.service;

import ma.projet.exo2.classes.Projet;
import ma.projet.exo2.classes.Tache;
import ma.projet.exo2.dao.IDao;
import ma.projet.exo2.util.HibernateUtil;
import org.hibernate.Session;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjetService implements IDao<Projet> {

    @Override
    public Projet save(Projet p) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.save(p);
        session.getTransaction().commit();
        session.close();
        return p;
    }

    @Override
    public Projet update(Projet p) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.update(p);
        session.getTransaction().commit();
        session.close();
        return p;
    }

    @Override
    public void delete(Projet p) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.delete(p);
        session.getTransaction().commit();
        session.close();
    }

    @Override
    public Projet findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Projet p = session.get(Projet.class, id);
        session.close();
        return p;
    }

    @Override
    public List<Projet> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Projet> list = session.createQuery("from Projet", Projet.class).list();
        session.close();
        return list;
    }

    // 🔹 Liste des tâches planifiées pour un projet
    public List<Tache> listerTachesPlanifiees(Long projetId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Tache> taches = session.createQuery(
                        "from Tache t where t.projet.id = :id", Tache.class)
                .setParameter("id", projetId)
                .list();
        session.close();
        return taches;
    }
}
