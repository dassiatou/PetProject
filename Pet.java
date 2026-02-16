public class Pet {

    private String name;
    private String type;
    private int age;

    public Pet() {
        name = "Pet name";
        type = "Animal";
        age = 1;
    }
    public Pet(String type, String name, int age) {
        this.type = type;
        this.name = name;
        this.age = age;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setType(String type) {
        this.type = type;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public String getType() {
        return type;
    }
    public int getAge() {
        return age;
    }
    public String speak() {
        if (type.equalsIgnoreCase("dog"))
            return "Woof";
        else if (type.equalsIgnoreCase("cat"))
            return "Meow";
        else
            return "Noise";
    }
    public String toString() {
        return "Pet information:\n"
        + "Type: " + type + "\n"
        + "Name: " + name + "\n"
        + "Sound: " + speak() + "\n"
        + "Age:  " + age + "\n";
    }
}
    