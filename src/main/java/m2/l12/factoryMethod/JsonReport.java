package m2.l12.factoryMethod;

public class JsonReport implements Report {
    @Override
    public void report(String message) {
        System.out.println("JSON Report: " + message);
    }
}
