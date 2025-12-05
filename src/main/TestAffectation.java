package main;

import entities.*;

public class TestAffectation {
    public static void main(String[] args) {

        AffectationHashMap aff = new AffectationHashMap();

        Employe e1 = new Employe(1, "Ali", "Ben Ahmed", "RH", 3);
        Employe e2 = new Employe(2, "Sami", "Kacem", "IT", 2);
        Employe e3 = new Employe(3, "Noura", "Trabelsi", "Finance", 4);

        Departement d1 = new Departement(1, "RH", 5);
        Departement d2 = new Departement(2, "IT", 10);
        Departement d3 = new Departement(3, "Finance", 8);

        // Ajout
        aff.ajouterEmployeDepartement(e1, d1);
        aff.ajouterEmployeDepartement(e2, d2);
        aff.ajouterEmployeDepartement(e3, d3);

        System.out.println("=== Affectations ===");
        aff.afficherEmployesEtDepartements();

        // Tester ajout du même employé dans un autre département
        System.out.println("\n=== Ajout même employé e1 dans autre département ===");
        aff.ajouterEmployeDepartement(e1, d3);

        aff.afficherEmployesEtDepartements();
        // Observation : e1 n'a plus d1 → remplacé par d3

        // Suppression
        System.out.println("\nSuppression employé e2...");
        aff.supprimerEmploye(e2);
        aff.afficherEmployesEtDepartements();

        // Suppression spécifique
        System.out.println("\nSuppression e1 du département d3...");
        aff.supprimerEmployeEtDepartement(e1, d3);
        aff.afficherEmployesEtDepartements();

        // Recherche
        System.out.println("\nRecherche employé e3 : " + aff.rechercherEmploye(e3));
        System.out.println("Recherche département IT : " + aff.rechercherDepartement(d2));

        // Affichage séparé
        System.out.println("\nListe employés :");
        aff.afficherEmployes();

        System.out.println("\nListe départements :");
        aff.afficherDepartements();

        // Tri
        System.out.println("\n=== Map triée par ID employé ===");
        System.out.println(aff.trierMap());
    }
}
