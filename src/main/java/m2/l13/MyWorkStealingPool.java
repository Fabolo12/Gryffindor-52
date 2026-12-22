package m2.l13;

import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MyWorkStealingPool {
    static void main() throws InterruptedException {
        Collection<Callable<Void>> tasks = new ArrayList<>();
        ExecutorService executorService = Executors.newWorkStealingPool(10);

        for (int i = 0; i < 20; i++) {
            int taskNumber = i;
            Callable<Void> callable = () -> {
                System.out.println("Опрацьовано запит користувача №" + taskNumber + " на потоці " + Thread.currentThread().getName());
                TimeUnit.SECONDS.sleep(1);
                return null;
            };
            tasks.add(callable);
        }
        executorService.invokeAll(tasks);
    }
}
