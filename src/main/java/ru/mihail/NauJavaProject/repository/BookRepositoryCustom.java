package ru.mihail.NauJavaProject.repository;

import ru.mihail.NauJavaProject.model.Book;

import java.util.List;

/**
 * Интерфейс для репозитория, предназначен для работы с {@link Book}.
 * Предполагает реализацию с использованием Criteria API
 */
public interface BookRepositoryCustom {

    /**
     * Поиск одной или нескольких {@link Book} по названию
     */
    List<Book> findByTitle(String title);

    /**
     * Поиск одной или нескольких {@link Book}, количество страниц которых превышает указанное
     */
    List<Book> findBooksWithMorePagesThan(int pages);
}
