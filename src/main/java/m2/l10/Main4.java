package m2.l10;

import java.util.function.Consumer;

public class Main4 {
    private static int counter = 0;

    private static final Object STATIC_LOCK = new Object();

    private final Object instanceLock = new Object();

    private void incrementWithInstanceLock() {
        synchronized (instanceLock) {
            counter++;
        }
    }

    private void incrementWithStaticLock() {
        synchronized (STATIC_LOCK) {
            counter++;
        }
    }

    private static void run(String name, Consumer<Main4> action) throws InterruptedException {
        counter = 0;
        Main4 a = new Main4();
        Main4 b = new Main4();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1_000_000; i++) action.accept(a);
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1_000_000; i++) action.accept(b);
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println(name + ": " + counter + " (expected 2000000)");
    }

    public static void main(String[] args) throws InterruptedException {
        run("instance lock", Main4::incrementWithInstanceLock);
        run("static lock  ", Main4::incrementWithStaticLock);
    }
}
