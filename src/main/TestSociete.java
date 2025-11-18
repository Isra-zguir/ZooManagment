package main;

import entities.Employe;
import entities.SocieteArrayList;

public class TestSociete {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();

        Employe e1 = new Employe(1, "Ali", "Ben Ahmed", "RH", 3);
        Employe e2 = new Employe(2, "Sami", "Kacem", "IT", 2);
        Employe e3 = new Employe(3, "Noura", "Trabelsi", "Finance", 4);

        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);

        System.out.println(" Liste des employés :");
        societe.displayEmploye();

        System.out.println("\n Recherche par nom 'Sami' : " + societe.rechercherEmploye("Sami"));
        System.out.println(" Recherche par objet e2 : " + societe.rechercherEmploye(e2));

        System.out.println("\n🗑 Suppression de e1...");
        societe.supprimerEmploye(e1);
        societe.displayEmploye();

        System.out.println("\n Tri par ID :");
        societe.trierEmployeParId();
        societe.displayEmploye();

        System.out.println("\n Tri par Département, Nom, et Grade :");
        societe.trierEmployeParNomDépartementEtGrade();
        societe.displayEmploye();
    }
}
