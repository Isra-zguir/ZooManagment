package main;

import entities.*;

public class ZooManagment {
    public static void main(String[] args) {
        Animal lion = new Animal("Lion", "Simba", 5, true);
        Animal tiger = new Animal("Tiger", "Shera", 7, true);
        Animal elephant = new Animal("Elephant", "Dumbo", 10, true);

        Zoo myZoo = new Zoo("Belvidaire", "Tunis");
        myZoo.displayZoo();

        myZoo.addAnimal(lion);
        myZoo.addAnimal(tiger);
        myZoo.addAnimal(elephant);
        myZoo.displayAnimals();

        Aquatic aquatic = new Dolphin("Fish", "Nemo", 2, false, "Ocean", 12.5f);
        Dolphin dolphin = new Dolphin("Dolphin", "Flipper", 4, true, "Sea", 25.5f);
        Penguin penguin = new Penguin("Penguin", "Pingu", 3, false, "Arctic", 15.2f);

        myZoo.addAquaticAnimal((Aquatic) aquatic);
        myZoo.addAquaticAnimal(dolphin);
        myZoo.addAquaticAnimal(penguin);

        myZoo.displayAquaticSwim();
        myZoo.displayNumberOfAquaticsByType();

        System.out.println("Max Penguin Swimming Depth: " + myZoo.maxPenguinSwimmingDepth());
    }
}




