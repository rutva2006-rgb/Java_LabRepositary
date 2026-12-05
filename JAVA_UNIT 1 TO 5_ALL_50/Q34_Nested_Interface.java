class OuterNI {
    interface Message {
        void show();
    }
}

class Impl implements OuterNI.Message {
    public void show() {
        System.out.println("Nested interface method");
    }
}

public class Q34_Nested_Interface {
    public static void main(String[] args) {
        OuterNI.Message m = new Impl();
        m.show();
    }
}
