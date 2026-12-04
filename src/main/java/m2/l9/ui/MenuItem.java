package m2.l9.ui;

import m2.l9.Main;
import m2.l9.services.commands.AddTransaction;
import m2.l9.services.commands.Command;
import m2.l9.services.commands.ShowCategories;
import m2.l9.services.commands.ShowTransaction;

public enum MenuItem {
    //    SHOW_BALANCE("Show balance", ShowBalance.INSTANCE),
    ADD_TRANSACTION("Add transaction", new AddTransaction(Main.REPOSITORY)),
    SHOW_TRANSACTIONS("Show transactions", new ShowTransaction(Main.REPOSITORY)),
    SHOW_CATEGORIES("Show categories", new ShowCategories(Main.REPOSITORY)),
    EXIT("Exit", null);

    private final String label;

    private final Command command;

    MenuItem(String label, Command command) {
        this.label = label;
        this.command = command;
    }

    public void execute() {
        if (command == null) {
            System.exit(0);
        }

        System.out.println();
        command.execute();
    }

    @Override
    public String toString() {
        return ordinal() + 1 + ". " + label;
    }
}
