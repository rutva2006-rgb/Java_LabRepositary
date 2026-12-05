class SharedCounter {
    private int count = 0;

    synchronized void increment() {
        count++;
    }

    synchronized int get() {
        return count;
    }
}

public class Q42_Synchronized_Threads {
    public static void main(String[] args) throws InterruptedException {
        SharedCounter c = new SharedCounter();
        Runnable r = () -> {
            for (int i = 0; i < 10000; i++)
                c.increment();
        };
        Thread t1 = new Thread(r), t2 = new Thread(r);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Counter = " + c.get());
    }
}
