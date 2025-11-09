package main;

import entities.*;

public class ZooManagment {
    public static void main(String[] args) {
        // Create animals
        Animal lion = new Animal("Lion", "Simba", 5, true);
        Animal tiger = new Animal("Tiger", "Shera", 7, true);
        Animal elephant = new Animal("Elephant", "Dumbo", 10, true);
        Animal zebra = new Animal("Zebra", "Marty", 6, true);

        // Test invalid age
        Animal monkey = new Animal("Monkey", "Abu", -2, true);

        // Create a zoo with only 3 cages
        Zoo myZoo = new Zoo("Belvidaire", "Tunis");
        myZoo.displayZoo();

        try {
            myZoo.addAnimal(lion);
            myZoo.addAnimal(tiger);
            myZoo.addAnimal(elephant);
            myZoo.addAnimal(zebra); // This will trigger ZooFullException
        } catch (ZooFullException e) {
            System.out.println("⚠️ Exception: " + e.getMessage());
        }

        myZoo.displayAnimals();
    }
}





