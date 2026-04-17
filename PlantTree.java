class Plants {
    void eat() {
        System.out.println("Plant is absorbing nutrients");
    }
}

class Leaf extends Plants {
    void bark() {
        System.out.println("Leaf is growing");
    }
}

class Color extends Leaf {
    void weep() {
        System.out.println("Color is changing");
    }
}

public class PlantTree {
    public static void main(String[] args) {
        Color pi = new Color();

        pi.eat();   
        pi.bark();  
        pi.weep();  
    }
}
