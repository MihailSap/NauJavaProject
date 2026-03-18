package ru.mihail.NauJavaProject.repository;

import ru.mihail.NauJavaProject.model.Book;

import java.util.List;

public interface BookRepositoryCustom {

    List<Book> findByTitle(String title);

    List<Book> findBooksWithMorePagesThan(int pages);
}
