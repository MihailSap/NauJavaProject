package ru.mihail.NauJavaProject.command;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.mihail.NauJavaProject.service.CommandMetricsService;
import ru.mihail.NauJavaProject.model.Book;
import ru.mihail.NauJavaProject.exception.BookAlreadyExistsException;
import ru.mihail.NauJavaProject.exception.BookNotFoundException;
import ru.mihail.NauJavaProject.service.BookService;

@Component
public class CommandProcessor {

    private final BookService bookService;

    private final CommandsProperties commandsProperties;

    private final CommandMetricsService commandMetrics;

    @Autowired
    public CommandProcessor(
            BookService bookService, CommandsProperties commandsProperties, CommandMetricsService commandMetrics) {
        this.bookService = bookService;
        this.commandsProperties = commandsProperties;
        this.commandMetrics = commandMetrics;
    }

    public void processCommand(String input)
            throws BookAlreadyExistsException, BookNotFoundException {
        String[] cmd = input.split(" ");
        String command = cmd[0];
        commandMetrics.incrementCommandCounter(command);
        switch (command) {
            case "create" -> handleCreate(cmd);
            case "read" -> handleRead(cmd);
            case "update-title" -> handleUpdateTitle(cmd);
            case "update-pages-count" -> handleUpdatePagesCount(cmd);
            case "delete" -> handleDelete(cmd);
            case "metrics" -> commandMetrics.printCommandMetrics();
            case "help" -> commandsProperties.print();
            default -> System.out.println("Введена неизвестная команда...");
        }
    }

    private void handleCreate(String[] cmd) throws BookAlreadyExistsException {
        if (cmd.length != 4) {
            System.out.println("Некорректное количество аргументов");
            return;
        }

        String id = cmd[1];
        String title = cmd[2];
        String pagesCount = cmd[3];

        if (!InputUtils.isIdValid(id)) {
            System.out.println("Введён некорректный id");
            return;
        }
        if (!InputUtils.isTitleValid(title)) {
            System.out.println("Введено некорректное название");
            return;
        }
        if (!InputUtils.isPagesCountValid(pagesCount)) {
            System.out.println("Введено некорректное количество страниц");
            return;
        }

        bookService.createBook(Long.valueOf(id), title, Integer.parseInt(pagesCount));
        System.out.println("Книга успешно добавлена");
    }

    private void handleRead(String[] cmd) throws BookNotFoundException {
        if (cmd.length != 2) {
            System.out.println("Некорректное количество аргументов");
            return;
        }

        String id = cmd[1];
        if (!InputUtils.isIdValid(id)) {
            System.out.println("Введён некорректный id");
            return;
        }

        Book book = bookService.findById(Long.valueOf(id));
        System.out.printf("Книга: %s%n", book);
    }

    private void handleUpdateTitle(String[] cmd) throws BookNotFoundException {
        if (cmd.length != 3) {
            System.out.println("Некорректное количество аргументов");
            return;
        }

        String id = cmd[1];
        String title = cmd[2];

        if (!InputUtils.isIdValid(id)) {
            System.out.println("Введён некорректный id");
            return;
        }
        if (!InputUtils.isTitleValid(title)) {
            System.out.println("Введено некорректное название");
            return;
        }

        bookService.updateTitle(Long.valueOf(id), title);
        System.out.println("Название книги успешно обновлено");
    }

    private void handleUpdatePagesCount(String[] cmd) throws BookNotFoundException {
        if (cmd.length != 3) {
            System.out.println("Некорректное количество аргументов");
            return;
        }

        String id = cmd[1];
        String pagesCount = cmd[2];

        if (!InputUtils.isIdValid(id)) {
            System.out.println("Введён некорректный id");
            return;
        }
        if (!InputUtils.isPagesCountValid(pagesCount)) {
            System.out.println("Введено некорректное количество страниц");
            return;
        }

        bookService.updatePagesCount(Long.valueOf(id), Integer.parseInt(pagesCount));
        System.out.println("Количество страниц книги успешно обновлено");
    }

    private void handleDelete(String[] cmd) throws BookNotFoundException {
        if (cmd.length != 2) {
            System.out.println("Некорректное количество аргументов");
            return;
        }

        String id = cmd[1];

        if (!InputUtils.isIdValid(id)) {
            System.out.println("Введён некорректный id");
            return;
        }

        bookService.deleteById(Long.valueOf(id));
        System.out.println("Книга успешно удалена");
    }
}
