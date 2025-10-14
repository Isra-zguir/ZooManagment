package entities;

public class Animal {
    private String type;
    private String name;
    private int age;
    private boolean isMammal;

    public Animal() {}

    public Animal(String type, String name, int age, boolean isMammal) {
        this.type = type;
        setName(name);
        setAge(age);
        this.isMammal = isMammal;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getName() { return name; }
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) this.name = name;
        else this.name = "Unknown";
    }

    public int getAge() { return age; }
    public void setAge(int age) {
        if (age >= 0) this.age = age;
        else this.age = 0;
    }

    public boolean isMammal() { return isMammal; }
    public void setMammal(boolean isMammal) { this.isMammal = isMammal; }

    @Override
    public String toString() {
        return "Animal [type=" + type + ", name=" + name + ", age=" + age + ", isMammal=" + isMammal + "]";
    }
}

