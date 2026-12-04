package m2.l9.mappers;

import m2.l9.models.Category;
import m2.l9.models.Transaction;
import m2.l9.models.TransactionType;
import m2.l9.utils.Money;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class TransactionMapper {

    private TransactionMapper() {
    }

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss yyyy-MM-dd");

    public static String formatToCsv(final Transaction transaction) {
        return transaction.getId() + "," + formatToCsvWithoutId(transaction);
    }

    public static String formatToCsvWithoutId(final Transaction transaction) {
        return new StringBuilder()
                .append(transaction.getType()).append(",")
                .append(transaction.getCategory()).append(",")
                .append(transaction.getDescription()).append(",")
                .append(Money.format(transaction.getCentsAmount())).append(",")
                .append(transaction.getTimestamp().format(FORMATTER))
                .toString();
    }

    public static Transaction parseFromCsv(final String line) {
        final String[] parts = line.split(",");
        if (parts.length != 6) {
            throw new IllegalArgumentException("Invalid CSV format");
        }
        final UUID id = UUID.fromString(parts[0]);
        final TransactionType type = TransactionType.valueOf(parts[1]);
        final Category category = Category.valueOf(parts[2]);
        final String description = parts[3];
        final long centsAmount = Money.parse(parts[4]);
        final LocalDateTime timestamp = LocalDateTime.parse(parts[5], FORMATTER);
        return new Transaction(id, type, category, description, centsAmount, timestamp);
    }

    public static Transaction parseFromCsvWithoutId(final String line) {
        final String[] parts = line.split(",");
        if (parts.length != 5) {
            throw new IllegalArgumentException("Invalid CSV format");
        }
        final TransactionType type = TransactionType.valueOf(parts[0]);
        final Category category = Category.valueOf(parts[1]);
        final String description = parts[2];
        final long centsAmount = Money.parse(parts[3]);
        final LocalDateTime timestamp = LocalDateTime.parse(parts[4], FORMATTER);
        return new Transaction(null, type, category, description, centsAmount, timestamp);
    }
}
