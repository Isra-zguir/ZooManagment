package entities;

import enums.Food;
import interfaces.Omnivore;

public class Terrestrial extends Animal implements Omnivore<Food> {
    private int legs;

    public Terrestrial() {}

    public Terrestrial(String type, String name, int age, boolean isMammal, int legs) {
        super(type, name, age, isMammal);
        this.legs = legs;
    }

    public int getLegs() { return legs; }
    public void setLegs(int legs) { this.legs = legs; }

    @Override
    public String toString() {
        return super.toString() + " Terrestrial [legs=" + legs + "]";
    }

    @Override
    public void eatMeat(Food meat) {
        if (meat == Food.MEAT || meat == Food.BOTH)
            System.out.println(getName() + " (terrestrial) is eating meat.");
        else
            System.out.println(getName() + " cannot eat plants only.");
    }

    @Override
    public void eatPlant(Food plant) {
        if (plant == Food.PLANT || plant == Food.BOTH)
            System.out.println(getName() + " (terrestrial) is eating plants.");
        else
            System.out.println(getName() + " cannot eat only meat.");
    }

    @Override
    public void eatPlantAndMeet(Food food) {
        if (food == Food.BOTH)
            System.out.println(getName() + " (terrestrial) is eating both plants and meat.");
        else
            System.out.println(getName() + " prefers a mixed diet (BOTH).");
    }
}
