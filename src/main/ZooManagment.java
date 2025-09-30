package main;

import entities.Animal;
import entities.Zoo;

public class ZooManagment {
    public static void main(String[] args) {
        // Create animals
        Animal lion = new Animal("Lion", "Simba", 5, true);
        Animal tiger = new Animal("Tiger", "Shera", 7, true);
        Animal elephant = new Animal("Elephant", "Dumbo", 10, true);

        // Create zoo
        Zoo myZoo = new Zoo("Belvidaire", "Tunis");

        myZoo.displayZoo();

        // Add animals
        System.out.println("Adding Simba: " + myZoo.addAnimal(lion));
        System.out.println("Adding Shera: " + myZoo.addAnimal(tiger));
        System.out.println("Adding Dumbo: " + myZoo.addAnimal(elephant));
        System.out.println("Adding Simba again: " + myZoo.addAnimal(lion)); // Duplicate test

        // Display animals
        myZoo.displayAnimals();

        // Search animals
        System.out.println("Index of Simba: " + myZoo.searchAnimal(lion));
        Animal fakeLion = new Animal("Lion", "Simba", 5, true);
        System.out.println("Index of fake Simba: " + myZoo.searchAnimal(fakeLion));

        // Remove animal
        System.out.println("Removing Shera: " + myZoo.removeAnimal(tiger));
        myZoo.displayAnimals();

        // Compare zoos
        Zoo zoo2 = new Zoo("Safari", "Sousse");
        zoo2.addAnimal(new Animal("Giraffe", "Longneck", 4, true));

        Zoo biggerZoo = Zoo.comparerZoo(myZoo, zoo2);
        System.out.println("Bigger Zoo: " + biggerZoo);
    }
}

