package ma.projet.exo1.test;

import ma.projet.exo1.classes.*;
import ma.projet.exo1.config.SpringConfig;
import ma.projet.exo1.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class Test {

    @Autowired
    private ProduitService produitService;
    @Autowired
    private CategorieService categorieService;
    @Autowired
    private CommandeService commandeService;
    @Autowired
    private LigneCommandeService ligneService;

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(SpringConfig.class);

        Test app = context.getBean(Test.class);
        app.run();

        context.close();
    }

    public void run() {
        Categorie c1 = new Categorie();
        c1.setCode("CAT01");
        c1.setLibelle("Informatique");
        categorieService.create(c1);

        Produit p1 = new Produit();
        p1.setReference("ES12");
        p1.setPrix(120);
        p1.setCategorie(c1);
        produitService.create(p1);

        Produit p2 = new Produit();
        p2.setReference("ZR85");
        p2.setPrix(100);
        p2.setCategorie(c1);
        produitService.create(p2);

        Commande cmd = new Commande();
        cmd.setDate(LocalDate.of(2013, 3, 14));
        commandeService.create(cmd);

        LigneCommandeProduit l1 = new LigneCommandeProduit();
        l1.setProduit(p1);
        l1.setCommande(cmd);
        l1.setQuantite(7);
        ligneService.create(l1);

        System.out.println("Commande : " + cmd.getId() + "\tDate : " + cmd.getDate());
        System.out.println("Liste des produits :");
        System.out.println("Référence\tPrix\tQuantité");

        List<LigneCommandeProduit> lignes = produitService.getProduitsByCommande(cmd.getId());
        for (LigneCommandeProduit l : lignes) {
            Produit p = l.getProduit();
            System.out.println(p.getReference() + "\t" + p.getPrix() + " DH\t" + l.getQuantite());
        }
    }
}
