package m2.l9.services.commands;

import m2.l9.mappers.TransactionMapper;
import m2.l9.repositories.Repository;

public class ShowTransaction extends AbstractCommand {

    public ShowTransaction(final Repository repository) {
        super(repository);
    }

    @Override
    public void execute() {
        System.out.println("Showing transactions...");
        repository.getTransactions().forEach(t -> System.out.println(TransactionMapper.formatToCsv(t)));
    }
}
