package m2.l12.factoryMethod;

public class Client {
    static void main() {
        final ReportType reportType = ReportType.valueOf("JSON"); // from user input
        ReportCreator.createReport(reportType).report("This is a report");
    }
}
