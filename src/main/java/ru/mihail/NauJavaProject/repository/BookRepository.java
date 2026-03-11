package ru.mihail.NauJavaProject.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.mihail.NauJavaProject.model.Book;
import ru.mihail.NauJavaProject.exception.BookAlreadyExistsException;
import ru.mihail.NauJavaProject.exception.BookNotFoundException;

import java.util.Map;

@Component
public class BookRepository implements CrudRepository<Book, Long> {

    private final Map<Long, Book> booksStorage;

    @Autowired
    public BookRepository(Map<Long, Book> booksStorage) {
        this.booksStorage = booksStorage;
    }

    @Override
    public void create(Book book) throws BookAlreadyExistsException {
        long bookId = book.getId();
        if (booksStorage.containsKey(bookId)) {
            throw new BookAlreadyExistsException(bookId);
        }
        booksStorage.put(bookId, book);
    }

    @Override
    public Book read(Long bookId) throws BookNotFoundException {
        if (!booksStorage.containsKey(bookId)) {
            throw new BookNotFoundException(bookId);
        }
        return booksStorage.get(bookId);
    }

    @Override
    public void update(Book book) throws BookNotFoundException {
        long bookId = book.getId();
        if (!booksStorage.containsKey(bookId)) {
            throw new BookNotFoundException(bookId);
        }
        booksStorage.replace(bookId, book);
    }

    @Override
    public void delete(Long bookId) throws BookNotFoundException {
        if (!booksStorage.containsKey(bookId)) {
            throw new BookNotFoundException(bookId);
        }
        booksStorage.remove(bookId);
    }
}
