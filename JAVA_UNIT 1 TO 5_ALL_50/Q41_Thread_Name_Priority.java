public class Q41_Thread_Name_Priority {
    public static void main(String[] args) {
        Thread t = Thread.currentThread();
        t.setName("MainDemoThread");
        t.setPriority(Thread.MAX_PRIORITY);
        System.out.println("Name: " + t.getName());
        System.out.println("Priority: " + t.getPriority());
    }
}
