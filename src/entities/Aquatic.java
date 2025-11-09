package entities;

import enums.Food;
import interfaces.Carnivore;

public abstract class Aquatic extends Animal implements Carnivore<Food> {
    protected String habitat;

    public Aquatic() {}

    public Aquatic(String type, String name, int age, boolean isMammal, String habitat) {
        super(type, name, age, isMammal);
        this.habitat = habitat;
    }

    public String getHabitat() { return habitat; }
    public void setHabitat(String habitat) { this.habitat = habitat; }

    public abstract void swim();

    @Override
    public String toString() {
        return super.toString() + " Aquatic [habitat=" + habitat + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Aquatic other = (Aquatic) obj;
        return this.getName().equals(other.getName()) &&
                this.getAge() == other.getAge() &&
                this.habitat.equals(other.habitat);
    }

    @Override
    public void eatMeat(Food meat) {
        if (meat == Food.MEAT || meat == Food.BOTH)
            System.out.println(getName() + " is eating meat.");
        else
            System.out.println(getName() + " cannot eat plants.");
    }
}

