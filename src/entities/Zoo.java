package entities;

public class Zoo {
    private Animal[] animals;
    private String name;
    private String city;
    private int nbrAnimals;
    private final int nbrCages = 25;

    public Zoo() {
        animals = new Animal[nbrCages];
        nbrAnimals = 0;
    }

    public Zoo(String name, String city) {
        setName(name);
        setCity(city);
        animals = new Animal[nbrCages];
        nbrAnimals = 0;
    }

    public String getName() { return name; }
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) this.name = name;
        else this.name = "Unknown";
    }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public boolean addAnimal(Animal animal) {
        if (isZooFull()) return false;
        for (int i = 0; i < nbrAnimals; i++) {
            if (animals[i].getName().equals(animal.getName())) return false;
        }
        animals[nbrAnimals++] = animal;
        return true;
    }

    public void displayZoo() {
        System.out.println("Zoo [name=" + name + ", city=" + city + ", nbrCages=" + nbrCages + "]");
    }

    public void displayAnimals() {
        System.out.println("Animals in the zoo:");
        for (int i = 0; i < nbrAnimals; i++) System.out.println(animals[i]);
    }

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < nbrAnimals; i++) {
            if (animals[i].getName().equals(animal.getName())) return i;
        }
        return -1;
    }

    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if (index == -1) return false;
        for (int i = index; i < nbrAnimals - 1; i++) animals[i] = animals[i + 1];
        animals[nbrAnimals - 1] = null;
        nbrAnimals--;
        return true;
    }

    public boolean isZooFull() { return nbrAnimals >= nbrCages; }

    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        return (z1.nbrAnimals >= z2.nbrAnimals) ? z1 : z2;
    }

    @Override
    public String toString() {
        return "Zoo [name=" + name + ", city=" + city + ", nbrCages=" + nbrCages + ", nbrAnimals=" + nbrAnimals + "]";
    }
}

