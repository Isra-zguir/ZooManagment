package entities;

public class Aquatic extends Animal {
    protected String habitat;

    public Aquatic() {}

    public Aquatic(String type, String name, int age, boolean isMammal, String habitat) {
        super(type, name, age, isMammal);
        this.habitat = habitat;
    }

    public String getHabitat() { return habitat; }
    public void setHabitat(String habitat) { this.habitat = habitat; }

    public void swim() {
        System.out.println("This aquatic animal is swimming.");
    }

    @Override
    public String toString() {
        return super.toString() + " Aquatic [habitat=" + habitat + "]";
    }
}
