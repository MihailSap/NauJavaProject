package ru.mihail.NauJavaProject.service;

import ru.mihail.NauJavaProject.exception.BookNotFoundException;
import ru.mihail.NauJavaProject.model.Book;

import java.util.List;

/**
 * Сервис для работы с сущностью {@link Book}
 */
public interface BookService {

    /**
     * Получение книг по названию
     */
    List<Book> findByTitle(String title) throws BookNotFoundException;

    /**
     * Получение книг, количество страниц которых превышает указанное
     */
    List<Book> findWithGreaterPages(int pages) throws BookNotFoundException;

    /**
     * Получение количества книг
     */
    long getBooksCount();
}
