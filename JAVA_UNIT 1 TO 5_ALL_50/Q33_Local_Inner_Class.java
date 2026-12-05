public class Q33_Local_Inner_Class {
    public static void main(String[] args) {
        class Local {
            void display() {
                System.out.println("Local inner class");
            }
        }
        Local l = new Local();
        l.display();
    }
}
