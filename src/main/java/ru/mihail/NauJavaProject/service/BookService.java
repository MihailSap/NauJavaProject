package ru.mihail.NauJavaProject.service;

import ru.mihail.NauJavaProject.model.Book;
import ru.mihail.NauJavaProject.exception.BookAlreadyExistsException;
import ru.mihail.NauJavaProject.exception.BookNotFoundException;

public interface BookService {

    void createBook(Long id, String title, int pagesCount) throws BookAlreadyExistsException;

    Book findById(Long id) throws BookNotFoundException;

    void deleteById(Long id) throws BookNotFoundException;

    void updateTitle(Long id, String newTitle) throws BookNotFoundException;

    void updatePagesCount(Long id, int newPagesCount) throws BookNotFoundException;
}
