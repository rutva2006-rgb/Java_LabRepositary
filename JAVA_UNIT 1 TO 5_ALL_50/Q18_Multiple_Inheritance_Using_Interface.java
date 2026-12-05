interface Sports {
    void sports();
}

interface Academics {
    void academics();
}

class StudentActivities implements Sports, Academics {
    public void sports() {
        System.out.println("Sports activity");
    }

    public void academics() {
        System.out.println("Academic activity");
    }
}

public class Q18_Multiple_Inheritance_Using_Interface {
    public static void main(String[] args) {
        StudentActivities s = new StudentActivities();
        s.sports();
        s.academics();
    }
}
