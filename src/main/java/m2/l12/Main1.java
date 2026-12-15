package m2.l12;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Main1 {

    static void main() throws InterruptedException, ExecutionException, TimeoutException {
        final FibonacciRunnable fibonacciRunnable = new FibonacciRunnable(13);
        final Thread fibonacci = new Thread(fibonacciRunnable);
        fibonacci.start();
        fibonacci.join();
        System.out.println(fibonacciRunnable.index + "-е число Фібоначчі: " + fibonacciRunnable.result);

        FibonacciCallable fibonacciCallable = new FibonacciCallable(13);
        FutureTask<Integer> future = new FutureTask<>(fibonacciCallable);
        Thread thread = new Thread(future);
        thread.start();
        while (!future.isDone()) {
            Thread.yield();
        }
        final Integer number = future.get(1, TimeUnit.SECONDS);
        System.out.println(fibonacciCallable.index + "-е число Фібоначчі: " + number);

    }

    static class FibonacciCallable implements Callable<Integer> {
        private final int index;

        public FibonacciCallable(int index) {
            this.index = index;
        }

        @Override
        public Integer call() {
            int first = 0;
            int second = 1;
            if (index == 1) {
                return first;
            } else if (index == 2) {
                return second;
            } else {
                for (int i = 0; i < index - 2; i++) {
                    int temp = second;
                    second += first;
                    first = temp;
                }
                return second;
            }
        }
    }


    static class FibonacciRunnable implements Runnable {

        private final int index;

        private int result;

        public FibonacciRunnable(int index) {
            this.index = index;
        }

        @Override
        public void run() {
            int first = 0;
            int second = 1;

            if (index == 1) {
                result = first;
            } else if (index == 2) {
                result = second;
            } else {
                for (int i = 0; i < index - 2; i++) {
                    int temp = second;
                    second += first;
                    first = temp;
                }
                result = second;
            }
        }
    }
}
