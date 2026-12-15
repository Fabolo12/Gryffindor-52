package m2.l12.factoryMethod;

import java.util.HashMap;
import java.util.Map;

public class ReportCreator {

    private static final Map<ReportType, Report> REPORTS = new HashMap<>();

    public static Report createReport(ReportType reportType) {
        return switch (reportType) {
            case PDF -> REPORTS.computeIfAbsent(reportType, k -> new PDFReport());
            case XML -> REPORTS.computeIfAbsent(reportType, k -> new XMLReport());
            case JSON -> REPORTS.computeIfAbsent(reportType, k -> new JsonReport());
            default -> throw new IllegalArgumentException("Unknown report type: " + reportType);
        };
    }
}
