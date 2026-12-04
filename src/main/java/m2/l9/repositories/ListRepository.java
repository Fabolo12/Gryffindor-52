package m2.l9.repositories;

import m2.l9.exceptions.TransactionNotFound;
import m2.l9.models.Transaction;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class ListRepository implements Repository {
    private static final List<Transaction> TRANSACTIONS = new ArrayList<>();

    private static final ListRepository INSTANCE = new ListRepository();

    private ListRepository() {
    }

    public static ListRepository getInstance() {
        return INSTANCE;
    }

    // CRUD operations

    @Override
    public UUID createTransaction(final Transaction transaction) {
        TRANSACTIONS.add(transaction);
        return transaction.getId();
    }

    @Override
    public Transaction getTransaction(final UUID transactionId) {
        return TRANSACTIONS.stream()
                .filter(t -> t.getId().equals(transactionId))
                .findFirst()
                .orElseThrow(() -> new TransactionNotFound("Transaction not found for id: " + transactionId));
    }

    @Override
    public Optional<Transaction> findTransaction(final UUID transactionId) {
        return TRANSACTIONS.stream()
                .filter(t -> t.getId().equals(transactionId))
                .findFirst();
    }

    @Override
    public List<Transaction> getTransactions() {
        return new ArrayList<>(TRANSACTIONS);
    }

    @Override
    public void updateTransaction(final Transaction transaction) {
        findTransaction(transaction.getId())
                .ifPresentOrElse(
                        existing -> {
                            TRANSACTIONS.remove(existing);
                            TRANSACTIONS.add(transaction);
                        },
                        () -> {
                            throw new TransactionNotFound("Transaction not found for id: " + transaction.getId());
                        }
                );
    }

    @Override
    public void deleteTransaction(final UUID transactionId) {
        findTransaction(transactionId)
                .ifPresentOrElse(
                        TRANSACTIONS::remove,
                        () -> {
                            throw new TransactionNotFound("Transaction not found for id: " + transactionId);
                        }
                );
    }
}
