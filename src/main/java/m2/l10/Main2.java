package m2.l10;

import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Main2 {
    static void main() throws InterruptedException {
        final List<Horse> horses = List.of(
                new Horse("Horse 1"),
                new Horse("Horse 2"),
                new Horse("Horse 3"),
                new Horse("Horse 4"),
                new Horse("Horse 5")
        );

        System.out.println("Race started!");
        System.out.println("What horse will win the race?");
        final int horseNumber = new Scanner(System.in).nextInt() - 1;

        horses.stream()
//                .map(horse -> new Thread(horse))
                .map(Thread::new)
                .forEach(Thread::start);

        TimeUnit.SECONDS.sleep(12);
        horses.stream().min((h1, h2) -> Integer.compare(h2.getPosition(), h1.getPosition()))
                .ifPresent(winner -> {
                    System.out.println("The winner is " + Thread.currentThread().getName() + " with position " + winner.getPosition());
                    if (horses.indexOf(winner) == horseNumber) {
                        System.out.println("You won!");
                    } else {
                        System.out.println("You lost!");
                    }
                });
    }

    static class Horse implements Runnable {

        private final int speed;

        private int position;

        private final String name;

        public Horse(String name) {
            this.speed = new Random().nextInt(1, 10);
            this.name = name;
        }

        public int getPosition() {
            return position;
        }

        @Override
        public void run() {
            Thread.currentThread().setName(name);
            final String name = Thread.currentThread().getName();
            System.out.println(name + " is running at speed " + speed);

            for (int i = 0; i < 10; i++) {
                position += speed;
                System.out.println(name + ": " + ".".repeat(position));
                try {
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
