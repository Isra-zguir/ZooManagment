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

        Aquatic aquatic = new Aquatic("Fish", "Nemo", 2, false, "Ocean");
        Dolphin dolphin = new Dolphin("Dolphin", "Flipper", 4, true, "Sea", 25.5f);
        Penguin penguin = new Penguin("Penguin", "Pingu", 3, false, "Arctic", 15.2f);

        System.out.println(aquatic);
        System.out.println(dolphin);
        System.out.println(penguin);

        aquatic.swim();
        dolphin.swim();
        penguin.swim();
    }
}



