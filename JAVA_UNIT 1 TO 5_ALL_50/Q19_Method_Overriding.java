class Animal {
    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Bark");
    }
}

public class Q19_Method_Overriding {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();
    }
}
