package m2.l12;

import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Main2 {
    public static void main(String[] args) throws InterruptedException, ExecutionException, TimeoutException {
        //Створюємо ExecutorService на 2 потоки
        ExecutorService executorService = new ThreadPoolExecutor(
                2,
                2,
                60,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(10)
        );

        //Створюємо 5 завдань
        final List<MyRunnable> tasks = List.of(
                new MyRunnable(),
                new MyRunnable(),
                new MyRunnable(),
                new MyRunnable(),
                new MyRunnable()
        );

        //Надсилаємо на обробку список, що містить 5 завдань, які створено раніше
        final List<Future<Void>> futures = executorService.invokeAll(tasks, 6, TimeUnit.SECONDS);
        System.out.println("Main got futures");

        //Зупиняємо ExecutorService
        executorService.shutdown();

        try {
            TimeUnit.SECONDS.sleep(3);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Main: isShutdown = " + executorService.isShutdown());
        System.out.println("Main: isTerminated = " + executorService.isTerminated());
    }

    static class MyRunnable implements Callable<Void> {

        @Override
        public Void call() {
        // Додаємо 2 затримки часу. При зупинці ExecutorService побачимо, яка з них спрацює при спробі зупинити виконання завдання
            try {
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " sleep 1: " + e.getMessage());
            }
            try {
                TimeUnit.SECONDS.sleep(2);
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " sleep 2: " + e.getMessage());
            }
            System.out.println(Thread.currentThread().getName() + " done");
            return null;
        }
    }
}
