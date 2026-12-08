package m2.l10;

import java.util.concurrent.TimeUnit;

public class Main3 {

    private static volatile int count = 0;

    public static void main(String[] args) throws InterruptedException {
        final Runnable runnable = () -> {
            for (int i = 0; i < 5000; i++) {
                count++;
            }
        };

        new Thread(runnable).start();
        new Thread(runnable).start();

        TimeUnit.SECONDS.sleep(2);
        System.out.println("Count: " + count);
    }
}
