package m2.l9.services.commands;

public class ShowBalance implements Command {

    public static final ShowBalance INSTANCE = new ShowBalance();

    private ShowBalance() {
    }

    @Override
    public void execute() {
        System.out.println("Showing balance...");
        // TODO 10.11.2026
    }
}
