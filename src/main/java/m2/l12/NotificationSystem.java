package m2.l12;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class NotificationSystem {
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

    public void sendDelayedNotification(String message, long delayInSeconds) {
        Runnable notificationTask = () -> System.out.println("Notification: " + message);
        scheduler.schedule(notificationTask, delayInSeconds, TimeUnit.SECONDS);
    }

    public void shutdown() {
        scheduler.shutdown();
    }

    public static void main(String[] args) {
        NotificationSystem notificationSystem = new NotificationSystem();
        notificationSystem.sendDelayedNotification("Your order has been confirmed! Order #12345", 5);

        // Optionally, shutdown the scheduler once tasks are completed to avoid resource leakage
        notificationSystem.shutdown();
    }
}
