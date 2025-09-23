public class ZooManagment {
    public static void main(String[] args) {
        Animal lion = new Animal("Lion", "Simba", 5, true);
        Animal tiger = new Animal("Tiger", "Shera", 7, true);
        Animal elephant = new Animal("Elephant", "Dumbo", 10, true);

        Zoo myZoo = new Zoo("Belvidaire", "Tunis");

        myZoo.displayZoo();

        // Ajout des animaux
        System.out.println("Adding Simba: " + myZoo.addAnimal(lion));
        System.out.println("Adding Shera: " + myZoo.addAnimal(tiger));
        System.out.println("Adding Dumbo: " + myZoo.addAnimal(elephant));
        System.out.println("Adding Simba again: " + myZoo.addAnimal(lion)); // doit refuser (déjà existant)

        // Afficher les animaux
        myZoo.displayAnimals();

        // Recherche
        System.out.println("Index of Simba: " + myZoo.searchAnimal(lion));

        Animal fakeLion = new Animal("Lion", "Simba", 5, true);
        System.out.println("Index of fake Simba: " + myZoo.searchAnimal(fakeLion));

        // Suppression
        System.out.println("Removing Shera: " + myZoo.removeAnimal(tiger));
        myZoo.displayAnimals();

        // Comparaison entre deux zoos
        Zoo zoo2 = new Zoo("Safari", "Sousse");
        zoo2.addAnimal(new Animal("Giraffe", "Longneck", 4, true));

        Zoo biggerZoo = Zoo.comparerZoo(myZoo, zoo2);
        System.out.println("Bigger Zoo: " + biggerZoo);
    }
}


