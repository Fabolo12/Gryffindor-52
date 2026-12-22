package m2.l13;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MyCachedThreadPool {

    static void main() throws InterruptedException {
        ExecutorService executorService = Executors.newCachedThreadPool();
        for (int i = 0; i < 3; i++) {
            executorService.submit(new Task(i));
        }

        TimeUnit.SECONDS.sleep(1);
        System.out.println(executorService);	//(1)

        TimeUnit.SECONDS.sleep(5);

        executorService.submit(new Task(3));
        TimeUnit.SECONDS.sleep(1);
        System.out.println(executorService);	//(2)

        TimeUnit.SECONDS.sleep(10);

        System.out.println(executorService);	//(3)
        for (int i = 0; i < 7; i++) {
            executorService.submit(new Task(i));
        }

        TimeUnit.SECONDS.sleep(1);
        System.out.println(executorService);	//(4)
        executorService.shutdown();
    }

    static class Task implements Runnable {
        int taskNumber;

        public Task(int taskNumber) {
            this.taskNumber = taskNumber;
        }

        @Override
        public void run() {
            System.out.println("Опрацьовано запит користувача №" + taskNumber + " на потоці " + Thread.currentThread().getName());
        }
    }
}
