package m2.l9.repositories;

import m2.l9.models.Transaction;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class CSVRepository implements Repository {
    // TODO 27.10.2026

    private static final CSVRepository INSTANCE = new CSVRepository();

    private CSVRepository() {
    }

    public static CSVRepository getInstance() {
        return INSTANCE;
    }


    @Override
    public UUID createTransaction(final Transaction transaction) {
        return null;
    }

    @Override
    public Transaction getTransaction(final UUID transactionId) {
        return null;
    }

    @Override
    public Optional<Transaction> findTransaction(final UUID transactionId) {
        return Optional.empty();
    }

    @Override
    public List<Transaction> getTransactions() {
        return List.of();
    }

    @Override
    public void updateTransaction(final Transaction transaction) {

    }

    @Override
    public void deleteTransaction(final UUID transactionId) {

    }
}
