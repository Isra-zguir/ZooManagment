package main;

import entities.*;
import enums.Food;

public class ZooManagment {
    public static void main(String[] args) {
        Aquatic dolphin = new Dolphin("Mammal", "Dolly", 5, true, "Ocean", 25.5f);
        Penguin penguin = new Penguin("Bird", "Pingu", 3, false, "Antarctica", 10.2f);
        Terrestrial lion = new Terrestrial("Feline", "Simba", 7, true, 4);


        dolphin.swim();
        penguin.swim();


        dolphin.eatMeat(Food.MEAT);
        penguin.eatMeat(Food.PLANT); // should print cannot eat plants

        lion.eatMeat(Food.MEAT);
        lion.eatPlant(Food.PLANT);
        lion.eatPlantAndMeet(Food.BOTH);
    }
}






