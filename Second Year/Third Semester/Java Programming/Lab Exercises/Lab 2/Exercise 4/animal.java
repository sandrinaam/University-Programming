public class Animal {
    private String name;

    public Animal(){
        this.name = "";
    }

    public String make_sound() {
        return "";
    }
}

class Bird extends Animal {
    public String make_sound(){
        return "chiririk";
    }
}

class Mammal extends Animal {
    public String make_sound(){
        return "wrafff";
    }
}
