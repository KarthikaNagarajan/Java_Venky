package OOPS;

class Animal {
    public void sound() {
        System.out.println("Animal sound...");
    }
}

class Dog extends Animal {
    public void sound() {           // overriding method
        System.out.println("Boww Boww");
    }
}

class BIGcat extends Animal {
    
}

public class MethodOverirding {
    public static void main(String[] args) {

        Animal a1 = new Dog();
        a1.sound();  // Boww Boww

        Animal a2 = new BIGcat();
        a2.sound();  // Meow Meow
    }
}
