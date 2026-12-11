package m2.l11;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

    private int count1 = 0;

    private int count2 = 0;

    private String name = "Main";

    private static AtomicInteger atomicCount = new AtomicInteger(0);

    private final Object lock1 = new Object();
    private final Object lock2 = new Object();

    private static final Object STATIC_LOCK = new Object();

    private void incrementCount() throws InterruptedException {
        synchronized (lock1) {
            count1++;
            TimeUnit.MILLISECONDS.sleep(5);
        }
    }

    private void decrementCount() throws InterruptedException {
        synchronized (lock2) {
            count2--;
            TimeUnit.MILLISECONDS.sleep(5);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        final long start = LocalDateTime.now().getNano();

        new Main().run();
        new Main().run();

        final long end = LocalDateTime.now().getNano();
        System.out.println("Time taken: " + ((end - start) / 1_000_000) + " ms");

        int temp = 0;
        temp = temp + 1;

        atomicCount.addAndGet(1);
    }

    public void run() throws InterruptedException {
        final Thread thread1 = createThread();
        final Thread thread2 = createThread();

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join(Duration.ofMillis(100));

        System.out.println("count1 = " + count1 + ", count2 = " + count2);
    }

    private Thread createThread() {
        return new Thread(() -> {
            for (int i = 0; i < 500; i++) {
                try {
                    incrementCount();
                    decrementCount();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
    }
}