package ma.projet.exo2.Test;

import ma.projet.exo2.classes.Employe;
import ma.projet.exo2.classes.Projet;
import ma.projet.exo2.classes.Tache;
import ma.projet.exo2.service.EmployeService;
import ma.projet.exo2.service.ProjetService;
import ma.projet.exo2.service.TacheService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TestApp {
    public static void main(String[] args) {

        // 🔹 Formatter pour l'affichage
        DateTimeFormatter formatterJourMoisAn = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatterMoisLettre = DateTimeFormatter.ofPattern("dd MMMM yyyy");

        // 🔹 Initialisation du contexte Spring
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("ma.projet.exo2"); // package où sont tes services

        EmployeService es = context.getBean(EmployeService.class);
        ProjetService ps = context.getBean(ProjetService.class);
        TacheService ts = context.getBean(TacheService.class);

        // 🔹 Création employé
        Employe chef = new Employe();
        chef.setNom("Ahmed");
        chef.setPrenom("Ali");
        es.save(chef);

        // 🔹 Création projet
        Projet projet = new Projet();
        projet.setNom("Gestion de stock");
        projet.setDateDebut(LocalDate.of(2013, 1, 14));
        projet.setDateFin(LocalDate.of(2013, 4, 30));
        projet.setChefProjet(chef);
        ps.save(projet);

        // 🔹 Création tâches
        Tache t1 = new Tache();
        t1.setNom("Analyse");
        t1.setDateDebut(LocalDate.of(2013, 2, 10));
        t1.setDateFin(LocalDate.of(2013, 2, 20));
        t1.setPrix(800);
        t1.setProjet(projet);
        ts.save(t1);

        Tache t2 = new Tache();
        t2.setNom("Conception");
        t2.setDateDebut(LocalDate.of(2013, 3, 10));
        t2.setDateFin(LocalDate.of(2013, 3, 15));
        t2.setPrix(1200);
        t2.setProjet(projet);
        ts.save(t2);

        Tache t3 = new Tache();
        t3.setNom("Développement");
        t3.setDateDebut(LocalDate.of(2013, 4, 10));
        t3.setDateFin(LocalDate.of(2013, 4, 25));
        t3.setPrix(2000);
        t3.setProjet(projet);
        ts.save(t3);

        // 🔹 Affichage projet et tâches
        System.out.println("Projet : " + projet.getId() +
                "      Nom : " + projet.getNom() +
                "     Date début : " + projet.getDateDebut().format(formatterMoisLettre));
        System.out.println("Liste des tâches:");
        System.out.printf("%-4s %-15s %-18s %-18s\n", "Num", "Nom", "Date Début Réelle", "Date Fin Réelle");

        List<Tache> taches = ps.listerTachesPlanifiees((long) projet.getId());
        long num = 12; // commencer à 12 comme dans ton exemple
        for (Tache t : taches) {
            System.out.printf("%-4d %-15s %-18s %-18s\n",
                    num++,
                    t.getNom(),
                    t.getDateDebut().format(formatterJourMoisAn),
                    t.getDateFin().format(formatterJourMoisAn));
        }

        // 🔹 Fermeture du contexte Spring
        context.close();
    }
}
