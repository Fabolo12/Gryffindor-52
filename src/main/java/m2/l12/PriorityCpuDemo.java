package m2.l12;

import java.util.ArrayList;
import java.util.List;

public class PriorityCpuDemo {
    private static volatile boolean running = true;

    static class Worker extends Thread {
        long count = 0;

        Worker(int priority) {
            setPriority(priority);
        }

        @Override
        public void run() {
            while (running) count++;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        int cores = Runtime.getRuntime().availableProcessors();
        List<Worker> low = new ArrayList<>();
        List<Worker> high = new ArrayList<>();

        for (int i = 0; i < cores; i++) {      // 2 × cores потоков → конкуренция за ядра
            low.add(new Worker(Thread.MIN_PRIORITY));
            high.add(new Worker(Thread.MAX_PRIORITY));
        }
        low.forEach(Thread::start);
        high.forEach(Thread::start);

        Thread.sleep(3000);
        running = false;
        for (Worker w : low) {
            w.join();
        }
        for (Worker w : high) {
            w.join();
        }

        long lowSum = low.stream().mapToLong(w -> w.count).sum();
        long highSum = high.stream().mapToLong(w -> w.count).sum();
        System.out.printf("MIN_PRIORITY: %,d%n", lowSum);
        System.out.printf("MAX_PRIORITY: %,d%n", highSum);
        System.out.printf("HIGH / LOW:   %.2f%n", (double) highSum / lowSum);
    }
}
