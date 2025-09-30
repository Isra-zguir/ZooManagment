package entities;

public class Animal {
    private String type;
    private String name;
    private int age;
    private boolean isMammal;

    // Constructor
    public Animal(String type, String name, int age, boolean isMammal) {
        this.type = type;
        setName(name);
        setAge(age);
        this.isMammal = isMammal;
    }

    // Getter & Setter for type
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    // Getter & Setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Name cannot be empty. Setting default name 'Unknown'.");
            this.name = "Unknown";
        }
    }

    // Getter & Setter for age
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Age cannot be negative. Setting age to 0.");
            this.age = 0;
        }
    }

    // Getter & Setter for isMammal
    public boolean isMammal() {
        return isMammal;
    }

    public void setMammal(boolean isMammal) {
        this.isMammal = isMammal;
    }

    @Override
    public String toString() {
        return "Animal [type=" + type + ", name=" + name + ", age=" + age + ", isMammal=" + isMammal + "]";
    }
}

