package ma.projet.exo3.test;

import ma.projet.exo3.beans.Femme;
import ma.projet.exo3.beans.Homme;
import ma.projet.exo3.beans.Mariage;
import ma.projet.exo3.service.FemmeService;
import ma.projet.exo3.service.HommeService;
import ma.projet.exo3.service.MariageService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TestApp {

    public static void main(String[] args) {

        // 🔹 Formatter pour l'affichage des dates
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // 🔹 Initialisation du contexte Spring
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("ma.projet.exo3");

        HommeService hommeService = context.getBean(HommeService.class);
        FemmeService femmeService = context.getBean(FemmeService.class);
        MariageService mariageService = context.getBean(MariageService.class);

        // 🔹 Création d'un homme
        Homme homme = new Homme();
        homme.setNom("SAFI");
        homme.setPrenom("SAID");
        hommeService.save(homme);

        // 🔹 Création de femmes
        Femme f1 = new Femme(); f1.setNom("RAMI"); f1.setPrenom("SALIMA"); femmeService.save(f1);
        Femme f2 = new Femme(); f2.setNom("ALI"); f2.setPrenom("AMAL"); femmeService.save(f2);
        Femme f3 = new Femme(); f3.setNom("ALAOUI"); f3.setPrenom("WAFA"); femmeService.save(f3);
        Femme f4 = new Femme(); f4.setNom("ALAMI"); f4.setPrenom("KARIMA"); femmeService.save(f4);

        // 🔹 Création de mariages en cours
        Mariage m1 = new Mariage();
        m1.setHomme(homme);
        m1.setFemme(f1);
        m1.setDateDebut(LocalDate.of(1990, 9, 3));
        m1.setNbrEnfants(4);
        mariageService.save(m1);

        Mariage m2 = new Mariage();
        m2.setHomme(homme);
        m2.setFemme(f2);
        m2.setDateDebut(LocalDate.of(1995, 9, 3));
        m2.setNbrEnfants(2);
        mariageService.save(m2);

        Mariage m3 = new Mariage();
        m3.setHomme(homme);
        m3.setFemme(f3);
        m3.setDateDebut(LocalDate.of(2000, 11, 4));
        m3.setNbrEnfants(3);
        mariageService.save(m3);

        // 🔹 Mariage échoué
        Mariage m4 = new Mariage();
        m4.setHomme(homme);
        m4.setFemme(f4);
        m4.setDateDebut(LocalDate.of(1989, 9, 3));
        m4.setDateFin(LocalDate.of(1990, 9, 3));
        m4.setNbrEnfants(0);
        mariageService.save(m4);

        // 🔹 Affichage
        System.out.println("Nom : " + homme.getNom() + " " + homme.getPrenom());

        // Mariages en cours
        System.out.println("Mariages En Cours :");
        List<Mariage> mariages = mariageService.findAll();
        long num = 1;
        for (Mariage m : mariages) {
            if (m.getDateFin() == null) {
                System.out.printf("%d. Femme : %s   Date Début : %s    Nbr Enfants : %d\n",
                        num++,
                        m.getFemme().getPrenom() + " " + m.getFemme().getNom(),
                        m.getDateDebut().format(formatter),
                        m.getNbrEnfants());
            }
        }

        // Mariages échoués
        System.out.println("\nMariages échoués :");
        num = 1;
        for (Mariage m : mariages) {
            if (m.getDateFin() != null) {
                System.out.printf("%d. Femme : %s  Date Début : %s    Date Fin : %s    Nbr Enfants : %d\n",
                        num++,
                        m.getFemme().getPrenom() + " " + m.getFemme().getNom(),
                        m.getDateDebut().format(formatter),
                        m.getDateFin().format(formatter),
                        m.getNbrEnfants());
            }
        }

        // 🔹 Fermeture du contexte Spring
        context.close();
    }
}
