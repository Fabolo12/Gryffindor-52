package m2.l9.repositories;

import m2.l9.models.Transaction;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Stream;

public interface Repository {

    // CRUD operations
    UUID createTransaction(final Transaction transaction);

    Transaction getTransaction(final UUID transactionId);

    Optional<Transaction> findTransaction(final UUID transactionId);

    List<Transaction> getTransactions();

    void updateTransaction(final Transaction transaction);

    void deleteTransaction(final UUID transactionId);
}
