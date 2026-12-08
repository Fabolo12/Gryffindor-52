package m2.l10;

import java.util.concurrent.TimeUnit;

public class Main {

    private static final MyInterrupt INTERRUPT = new MyInterrupt();

    static void main() throws InterruptedException {

        final String currentThreadName = Thread.currentThread().getName();

        System.out.println(currentThreadName + ": before call count()");

        final Runnable runnable = Main::count;
        final Thread thread = new Thread(runnable);
        thread.start();

        System.out.println(currentThreadName + ": after call count()");

        TimeUnit.SECONDS.sleep(2);
        System.out.println(currentThreadName + ": after sleep");
        INTERRUPT.interrupt();
    }

    private static void count() {
        try {
            for (int i = 0; i < 10; i++) {
                System.out.println(Thread.currentThread().getName() + ": " + i);

                final boolean interrupteded = INTERRUPT.interrupted();
                System.out.println(Thread.currentThread().getName() + ": interrupteded = " + interrupteded);

                final boolean interrupted = INTERRUPT.isInterrupted();
                System.out.println(Thread.currentThread().getName() + ": interrupted = " + interrupted);

                if (interrupted) {
                    System.out.println(Thread.currentThread().getName() + ": interrupted");
                    return;
                }

                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
//        new MyThread().start();
    }

    static class MyThread extends Thread {
        @Override
        public void run() {
            try {
                for (int i = 0; i < 10; i++) {
                    System.out.println(Thread.currentThread().getName() + ": " + i);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    static class MyInterrupt {
        private boolean interrupted;

        public boolean isInterrupted() {
            return interrupted;
        }

        public void interrupt() {
            this.interrupted = true;
        }

        public boolean interrupted() {
            final boolean tmp = interrupted;
            interrupted = false;
            return tmp;
        }
    }
}
