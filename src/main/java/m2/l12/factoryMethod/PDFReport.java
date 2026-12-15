package m2.l12.factoryMethod;

public class PDFReport implements  Report {
    @Override
    public void report(String message) {
        System.out.println("PDF Report: " + message);
    }
}
