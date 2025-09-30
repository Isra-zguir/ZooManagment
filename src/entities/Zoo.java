package entities;

public class Zoo {
    private Animal[] animals;
    private String name;
    private String city;
    private int nbrAnimals;
    private final int nbrCages = 25; // Maximum cages

    // Constructors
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

    // Getter & Setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Zoo name cannot be empty. Setting default name 'Unknown'.");
            this.name = "Unknown";
        }
    }

    // Getter & Setter for city
    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    // Add animal
    public boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            System.out.println("Cannot add " + animal.getName() + ": The zoo is full!");
            return false;
        }

        // Ensure the animal is unique
        for (int i = 0; i < nbrAnimals; i++) {
            if (animals[i].getName().equals(animal.getName())) {
                System.out.println("Cannot add " + animal.getName() + ": Already exists in the zoo.");
                return false;
            }
        }

        animals[nbrAnimals++] = animal;
        return true;
    }

    // Display zoo info
    public void displayZoo() {
        System.out.println("Zoo [name=" + name + ", city=" + city + ", nbrCages=" + nbrCages + "]");
    }

    // Display all animals
    public void displayAnimals() {
        System.out.println("Animals in the zoo:");
        for (int i = 0; i < nbrAnimals; i++) {
            System.out.println(animals[i]);
        }
    }

    // Search for an animal
    public int searchAnimal(Animal animal) {
        for (int i = 0; i < nbrAnimals; i++) {
            if (animals[i].getName().equals(animal.getName())) {
                return i;
            }
        }
        return -1;
    }

    // Remove animal
    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if (index == -1) return false;

        for (int i = index; i < nbrAnimals - 1; i++) {
            animals[i] = animals[i + 1];
        }
        animals[nbrAnimals - 1] = null;
        nbrAnimals--;
        return true;
    }

    // Check if zoo is full
    public boolean isZooFull() {
        return nbrAnimals >= nbrCages;
    }

    // Compare two zoos
    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        return (z1.nbrAnimals >= z2.nbrAnimals) ? z1 : z2;
    }

    @Override
    public String toString() {
        return "Zoo [name=" + name + ", city=" + city + ", nbrCages=" + nbrCages + ", nbrAnimals=" + nbrAnimals + "]";
    }
}
