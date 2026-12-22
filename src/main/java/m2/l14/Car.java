package m2.l14;

public class Car {

    private int wheels;

    public static Door createDoor() {
        Car car = new Car();
        return car.new Door();
    }

    private void infoCar() {
        System.out.println("Это машина");
    }

    public class Door {
        int width, height;

        public Door() {
            infoCar();
        }

        private void infoDoor() {
            System.out.println("Это дверь");
        }

        public int getWheels() {
            return wheels;
        }
    }
}

