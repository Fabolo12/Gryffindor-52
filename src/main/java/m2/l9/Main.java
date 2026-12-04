package m2.l9;

import m2.l9.mappers.TransactionMapper;
import m2.l9.models.Category;
import m2.l9.models.Transaction;
import m2.l9.models.TransactionType;
import m2.l9.repositories.ListRepository;
import m2.l9.repositories.Repository;
import m2.l9.ui.Console;
import m2.l9.utils.Money;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {

    public static final Repository REPOSITORY = ListRepository.getInstance();

    private static final Random RANDOM = new Random();

    static void main() {
//        final Console console = new Console();
//        console.show();

        createRandomTransaction(20).forEach(REPOSITORY::createTransaction);
        REPOSITORY.getTransactions().forEach(t -> System.out.println(TransactionMapper.formatToCsv(t)));

        final long sum = REPOSITORY.getTransactions().stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .filter(t -> t.getCategory() == Category.TOYS)
                .filter(t -> t.getTimestamp().isAfter(LocalDateTime.now().minusDays(7)))
                .mapToLong(Transaction::getCentsAmount)
                .sum();
        System.out.println("Sum of expenses for TOYS in the last 7 days: " + Money.format(sum));

        REPOSITORY.getTransactions().stream()
                .filter(t -> t.getType() == TransactionType.INCOME)
                .map(Transaction::getTimestamp)
                .map(LocalDateTime::getDayOfWeek)
                .distinct()
                .toList().stream()
                .peek(day -> {
                    if (day.getValue() < 1 || day.getValue() > 5) {
                        System.out.println("Income transaction occurred on a weekend: " + day);
                    }
                })
                .filter(day -> day.getValue() >= 1 && day.getValue() <= 5) // Filter for weekdays (Monday to Friday)
                .forEach(day -> System.out.println("Income transaction occurred on: " + day));

    }

    private static List<Transaction> createRandomTransaction(final int count) {
        final List<Transaction> transactions = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            transactions.add(new Transaction(
                    null,
                    getRandomTransactionType(),
                    getRandomCategory(),
                    "Example description",
                    RANDOM.nextLong(1_000_000),
                    getRandomTimestamp()
            ));
        }

        return transactions;
    }

    private static TransactionType getRandomTransactionType() {
        final TransactionType[] values = TransactionType.values();
        return values[RANDOM.nextInt(values.length)];
    }

    private static Category getRandomCategory() {
        final Category[] values = Category.values();
        return values[RANDOM.nextInt(values.length)];
    }

    private static LocalDateTime getRandomTimestamp() {
        final int daysAgo = RANDOM.nextInt(-30, 30);
        return LocalDateTime.now().minusDays(daysAgo);
    }

}
