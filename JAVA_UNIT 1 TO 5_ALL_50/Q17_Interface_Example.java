interface Greeting {
    void greet();
}

class EnglishGreeting implements Greeting {
    public void greet() {
        System.out.println("RUTVA");
    }
}

public class Q17_Interface_Example {
    public static void main(String[] args) {
        Greeting g = new EnglishGreeting();
        g.greet();
    }
}
