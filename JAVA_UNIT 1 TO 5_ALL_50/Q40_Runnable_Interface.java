class RunnableWorker implements Runnable {
    public void run() {
        System.out.println("Runnable thread running");
    }
}

public class Q40_Runnable_Interface {
    public static void main(String[] args) {
        Thread t = new Thread(new RunnableWorker());
        t.start();
    }
}
