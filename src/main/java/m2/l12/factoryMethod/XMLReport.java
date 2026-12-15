package m2.l12.factoryMethod;

public class XMLReport implements Report {
    @Override
    public void report(String message) {
        System.out.println("XML Report: " + message);
    }
}
