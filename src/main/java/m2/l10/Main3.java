package m2.l10;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

public class Main3 {

    private static int count = 0;

    public static synchronized void incrementCount() {
        count++;
    }

    public static void main(String[] args) throws InterruptedException {
        final Runnable runnable = () -> {
            for (int i = 0; i < 500000; i++) {
                incrementCount();
            }
        };

        final long start = LocalDateTime.now().getNano();
        final Thread thread1 = new Thread(runnable);
        final Thread thread2 = new Thread(runnable);
        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Count: " + count);
        final long end = LocalDateTime.now().getNano();
        System.out.println("Time taken: " + ((end - start) / 1_000_000) + " ms");
    }
}
