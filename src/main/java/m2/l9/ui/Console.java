package m2.l9.ui;

import java.util.stream.Stream;

public class Console {
    public void show() {
        do {
            System.out.println();
            System.out.println("Welcome to the Personal Wallet Application!");
            System.out.println("Please select an option from the menu:");

            Stream.of(MenuItem.values()).forEach(System.out::println);

            final UIReader reader = UIReader.getConsoleReader();
            final int userChoice = Integer.parseInt(reader.readLine());

            MenuItem.values()[userChoice - 1].execute();
        } while (true);
    }
}
