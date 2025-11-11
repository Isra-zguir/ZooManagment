package main;

import entities.Departement;
import entities.DepartementHashSet;

public class TestDepartement {
    public static void main(String[] args) {
        DepartementHashSet gestion = new DepartementHashSet();

        Departement d1 = new Departement(1, "RH", 5);
        Departement d2 = new Departement(2, "IT", 10);
        Departement d3 = new Departement(3, "Finance", 8);

        gestion.ajouterDepartement(d1);
        gestion.ajouterDepartement(d2);
        gestion.ajouterDepartement(d3);

        System.out.println("📋 Liste des départements :");
        gestion.displayDepartement();

        System.out.println("\n🔍 Recherche par nom 'IT' : " + gestion.rechercherDepartement("IT"));
        System.out.println("🔍 Recherche par objet d2 : " + gestion.rechercherDepartement(d2));

        System.out.println("\n🗑 Suppression de d1...");
        gestion.supprimerDepartement(d1);
        gestion.displayDepartement();

        System.out.println("\n📊 Tri par ID :");
        System.out.println(gestion.trierDepartementById());
    }
}

