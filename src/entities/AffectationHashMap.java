package entities;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class AffectationHashMap {

    private HashMap<Employe, Departement> map = new HashMap<>();


    public void ajouterEmployeDepartement(Employe e, Departement d) {
        map.put(e, d);

    }


    public void afficherEmployesEtDepartements() {
        if (map.isEmpty()) {
            System.out.println("Aucune affectation disponible.");
            return;
        }
        for (Map.Entry<Employe, Departement> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }


    public void supprimerEmploye(Employe e) {
        map.remove(e);
    }


    public void supprimerEmployeEtDepartement(Employe e, Departement d) {
        map.remove(e, d);
    }


    public void afficherEmployes() {
        System.out.println("Liste des employés :");
        for (Employe e : map.keySet()) {
            System.out.println(e);
        }
    }


    public void afficherDepartements() {
        System.out.println("Liste des départements :");
        for (Departement d : map.values()) {
            System.out.println(d);
        }
    }


    public boolean rechercherEmploye(Employe e) {
        return map.containsKey(e);
    }


    public boolean rechercherDepartement(Departement d) {
        return map.containsValue(d);
    }


    public TreeMap<Employe, Departement> trierMap() {
        return new TreeMap<>(map); // Trie selon compareTo d'Employe → par ID
    }
}

