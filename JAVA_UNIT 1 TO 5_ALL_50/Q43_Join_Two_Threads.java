class LoopThread extends Thread {
    private final String label;

    LoopThread(String label) {
        this.label = label;
    }

    public void run() {
        for (int i = 1; i <= 5; i++)
            System.out.println(label + " " + i);
    }
}

public class Q43_Join_Two_Threads {
    public static void main(String[] args) throws InterruptedException {
        LoopThread a = new LoopThread("Thread A"), b = new LoopThread("Thread B");
        a.start();
        a.join();
        b.start();
        b.join();
        System.out.println("Both completed");
    }
}
