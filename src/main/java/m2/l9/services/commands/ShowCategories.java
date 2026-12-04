package m2.l9.services.commands;

import m2.l9.models.Category;
import m2.l9.repositories.Repository;

import java.util.stream.Stream;

public class ShowCategories extends AbstractCommand {

    public ShowCategories(final Repository repository) {
        super(repository);
    }

    @Override
    public void execute() {
        Stream.of(Category.values()).forEach(System.out::println);
    }
}
