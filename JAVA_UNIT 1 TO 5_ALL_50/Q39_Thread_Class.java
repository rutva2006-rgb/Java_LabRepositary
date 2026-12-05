class WorkerThread extends Thread {
    public void run() {
        System.out.println("Thread is running");
    }
}

public class Q39_Thread_Class {
    public static void main(String[] args) {
        new WorkerThread().start();
    }
}
