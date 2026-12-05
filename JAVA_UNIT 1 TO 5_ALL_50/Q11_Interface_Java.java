interface Printable {
    void print();
}

class DemoPrinter implements Printable {
    public void print() {
        System.out.println("Interface method implemented");
    }
}

public class Q11_Interface_Java {
    public static void main(String[] args) {
        Printable p = new DemoPrinter();
        p.print();
    }
}
