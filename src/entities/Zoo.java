package entities;

public class Zoo {
    private Animal[] animals;
    private String name;
    private String city;
    private int nbrAnimals;
    private final int nbrCages = 3; // Reduced for Prosit 7

    private Aquatic[] aquaticAnimals = new Aquatic[10];
    private int nbrAquaticAnimals = 0;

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

    // Updated for Prosit 7
    public void addAnimal(Animal animal) throws ZooFullException {
        if (nbrAnimals >= nbrCages) {
            throw new ZooFullException("The zoo is full! Cannot add more animals.");
        }

        for (int i = 0; i < nbrAnimals; i++) {
            if (animals[i].getName().equals(animal.getName())) {
                System.out.println("Animal with name " + animal.getName() + " already exists!");
                return;
            }
        }

        animals[nbrAnimals++] = animal;
        System.out.println("✅ Animal added: " + animal.getName());
        System.out.println("📊 Total animals: " + nbrAnimals);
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

    public void addAquaticAnimal(Aquatic aquatic) {
        if (nbrAquaticAnimals < aquaticAnimals.length) {
            aquaticAnimals[nbrAquaticAnimals++] = aquatic;
        } else {
            System.out.println("No more space for aquatic animals!");
        }
    }

    public void displayAquaticSwim() {
        for (int i = 0; i < nbrAquaticAnimals; i++) {
            aquaticAnimals[i].swim();
        }
    }

    public float maxPenguinSwimmingDepth() {
        float maxDepth = 0;
        for (int i = 0; i < nbrAquaticAnimals; i++) {
            if (aquaticAnimals[i] instanceof Penguin) {
                float depth = ((Penguin) aquaticAnimals[i]).getSwimmingDepth();
                if (depth > maxDepth) maxDepth = depth;
            }
        }
        return maxDepth;
    }

    public void displayNumberOfAquaticsByType() {
        int countDolphins = 0;
        int countPenguins = 0;
        for (int i = 0; i < nbrAquaticAnimals; i++) {
            if (aquaticAnimals[i] instanceof Dolphin) countDolphins++;
            else if (aquaticAnimals[i] instanceof Penguin) countPenguins++;
        }
        System.out.println("Number of Dolphins: " + countDolphins);
        System.out.println("Number of Penguins: " + countPenguins);
    }

    @Override
    public String toString() {
        return "Zoo [name=" + name + ", city=" + city + ", nbrCages=" + nbrCages + ", nbrAnimals=" + nbrAnimals + "]";
    }
}



