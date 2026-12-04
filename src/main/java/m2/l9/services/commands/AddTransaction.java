package m2.l9.services.commands;

import m2.l9.mappers.TransactionMapper;
import m2.l9.models.Category;
import m2.l9.models.Transaction;
import m2.l9.models.TransactionType;
import m2.l9.repositories.Repository;
import m2.l9.utils.Money;

import java.time.LocalDateTime;

public class AddTransaction extends AbstractCommand {
    public AddTransaction(final Repository repository) {
        super(repository);
    }

    @Override
    public void execute() {
        System.out.printf("""
                Write you transaction details in the following format: type, category, description, amount, timestamp
                Example: %s""", createTransactionExample());
        final String userTransaction = reader.readLine();
        final Transaction transaction = TransactionMapper.parseFromCsvWithoutId(userTransaction);
        repository.createTransaction(transaction);
        System.out.println("Transaction added successfully!");
    }

    private String createTransactionExample() {
        return TransactionMapper.formatToCsvWithoutId(new Transaction(
                null,
                TransactionType.EXPENSE,
                Category.BOOKS,
                "Example description",
                Money.parse("15.50"),
                LocalDateTime.now()
        ));
    }
}
