package m2.l14;

public class Tiger {

    static void main() {
        TigerThread thread1 = new TigerThread();
        Thread thread2 = new Thread() {
            public void run() {
                System.out.println("Тигр рычит");
            }
        };
        Thread thread3 = new Thread(() -> System.out.println("Тигр рычит"));

        Animal animal = new Animal() {
            @Override
            public void sound() {
                System.out.println("Тигр рычит");
            }

            @Override
            public void eat() {
                System.out.println("Тигр ест мясо");
            }
        };
    }

    private void info() {
        class Info {
            void show() {
                System.out.println("Это тигр");
            }
        }
        Info info = new Info();
        info.show();
    }

    private static class TigerThread extends Thread {
        public void run() {
            System.out.println("Тигр рычит");
        }
    }

    interface Animal {
        void sound();

        void eat();
    }
}




