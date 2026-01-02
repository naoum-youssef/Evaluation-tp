package ma.projet.exo2.service;

import ma.projet.exo2.classes.Tache;
import ma.projet.exo2.dao.IDao;
import ma.projet.exo2.util.HibernateUtil;
import org.hibernate.Session;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TacheService implements IDao<Tache> {

    @Override
    public Tache save(Tache t) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.save(t);
        session.getTransaction().commit();
        session.close();
        return t;
    }

    @Override
    public Tache update(Tache t) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.update(t);
        session.getTransaction().commit();
        session.close();
        return t;
    }

    @Override
    public void delete(Tache t) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        session.delete(t);
        session.getTransaction().commit();
        session.close();
    }

    @Override
    public Tache findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Tache t = session.get(Tache.class, id);
        session.close();
        return t;
    }

    @Override
    public List<Tache> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Tache> list = session.createQuery("from Tache", Tache.class).list();
        session.close();
        return list;
    }

    // 🔹 Tâches dont le prix > 1000 DH
    public List<Tache> tachesPrixSuperieur1000() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Tache> taches = session.createNamedQuery("Tache.findByPrixGreaterThan", Tache.class)
                .setParameter("prix", 1000.0)
                .list();
        session.close();
        return taches;
    }

    // 🔹 Tâches réalisées entre deux dates
    public List<Tache> tachesRealiseesEntre(LocalDate debut, LocalDate fin) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Tache> taches = session.createQuery(
                        "from Tache t where t.dateFin between :debut and :fin", Tache.class)
                .setParameter("debut", debut)
                .setParameter("fin", fin)
                .list();
        session.close();
        return taches;
    }
}

