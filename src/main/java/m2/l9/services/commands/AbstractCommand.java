package m2.l9.services.commands;

import m2.l9.repositories.Repository;
import m2.l9.ui.UIReader;

public abstract class AbstractCommand implements Command {

    protected final Repository repository;

    protected final UIReader reader = UIReader.getConsoleReader();

    protected AbstractCommand(final Repository repository) {
        this.repository = repository;
    }

}
