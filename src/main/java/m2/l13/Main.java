package m2.l13;

import java.time.format.DateTimeFormatter;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class Main {

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    static void main() throws Exception {
//        customPool();
//        singleThread();
//        fixedPool();
//        cachedPool();
//        workStealing();
//        scheduled();
        threadLocal();
    }

    // 1. ThreadPoolExecutor: 2 рабочих потока, очередь на 4 задачи
    static void customPool() {
        try (var pool = new ThreadPoolExecutor(
                2,
                2,
                0,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(4),
                new ThreadPoolExecutor.AbortPolicy()
        )) {
            pool.execute(() -> System.out.println(
                    Thread.currentThread().getName()
                            + " Генерируем отчёт"
            ));
        }
    }

    // 2. Один поток: шаги выполняются последовательно
    static void singleThread() {
        try (var pool = Executors.newSingleThreadExecutor()) {
            pool.execute(() -> System.out.println(
                    Thread.currentThread().getName()
                            + " Сначала сохраняем заказ"
            ));
            pool.execute(() -> System.out.println(
                    Thread.currentThread().getName()
                            + " Затем обновляем индекс"
            ));
        }
    }

    // 3. Фиксированный пул: до двух задач одновременно
    static void fixedPool() {
        int cores = Runtime.getRuntime().availableProcessors() * 2;
        System.out.println("Количество ядер: " + cores);
        try (var pool = Executors.newFixedThreadPool(2)) {
            for (String file : new String[]{"a.csv", "b.csv", "c.csv"}) {
                pool.execute(() -> System.out.printf("%s: обрабатываем %s%n",
                        Thread.currentThread().getName(), file));
            }
        }
    }

    // 4. Кешируемый пул: переиспользует свободные потоки
    // или создаёт новые, если свободных нет
    static void cachedPool() {
        try (var pool = Executors.newCachedThreadPool()) {
            for (String service : new String[]{"orders", "payments", "users"}) {
                pool.execute(() -> System.out.println(
                        Thread.currentThread().getName()
                                + " Проверяем сервис " + service));
            }
        }
    }

    // 5. Work-stealing: несколько независимых вычислений
    static void workStealing() throws Exception {
        try (var pool = Executors.newWorkStealingPool()) {
            var a = pool.submit(() -> 12 * 12);
            var b = pool.submit(() -> 20 * 20);
            System.out.println("Сумма квадратов: " + (a.get() + b.get()));
        }
    }

    // 6. Запланированный пул: один запуск с задержкой
    static void scheduled() throws Exception {
        try (var pool = Executors.newScheduledThreadPool(1)) {
            var task = pool.schedule(
                    () -> System.out.println("Прошла примерно секунда"),
                    1, TimeUnit.SECONDS);
            task.get();
        }

        try (var executorService = Executors.newScheduledThreadPool(2)) {
            final ScheduledFuture<?> future = executorService.scheduleAtFixedRate(
                    () -> System.out.println("Прошла примерно секунда"),
                    0, 5, TimeUnit.SECONDS);
            future.get();
        }
    }

    // 7. ThreadLocal: храним ID запроса в рамках рабочего потока
    static void threadLocal() {
        var requestId = new ThreadLocal<String>();

        try (var pool = Executors.newFixedThreadPool(2)) {
            pool.execute(() -> {
                requestId.set("req-42");
                System.out.println("Обрабатываем " + requestId.get());
            });

            // Тот же рабочий поток, но ID предыдущей задачи уже удалён.
            pool.execute(() -> System.out.println("После очистки: " + requestId.get()));
            pool.execute(() -> System.out.println("После очистки: " + requestId.get()));
            pool.execute(() -> System.out.println("После очистки: " + requestId.get()));
            pool.execute(() -> System.out.println("После очистки: " + requestId.get()));
        }

        new Thread(() -> {
            System.out.println("Обрабатываем " + requestId.get());
        }).start();
        new Thread(() -> {
            System.out.println("Обрабатываем " + requestId.get());
        }).start();
        new Thread(() -> {
            System.out.println("Обрабатываем " + requestId.get());
        }).start();
        new Thread(() -> {
            System.out.println("Обрабатываем " + requestId.get());
        }).start();
    }


}
