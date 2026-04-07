package ru.mihail.NauJavaProject.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.mihail.NauJavaProject.exception.BookNotFoundException;
import ru.mihail.NauJavaProject.model.Book;
import ru.mihail.NauJavaProject.repository.BookRepository;
import ru.mihail.NauJavaProject.repository.BookRepositoryCustom;
import ru.mihail.NauJavaProject.service.BookService;

import java.util.List;

/**
 * Сервис для получения {@link Book}
 */
@Service
public class BookServiceImpl implements BookService {

    private final BookRepositoryCustom bookRepositoryCustom;
    private final BookRepository bookRepository;

    @Autowired
    public BookServiceImpl(BookRepositoryCustom bookRepositoryCustom, BookRepository bookRepository) {
        this.bookRepositoryCustom = bookRepositoryCustom;
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> findByTitle(String title) throws BookNotFoundException {
        List<Book> books = bookRepositoryCustom.findByTitle(title);
        if(books.isEmpty()){
            throw new BookNotFoundException("Не найдено ни одной книги с title=%s".formatted(title));
        }
        return books;
    }

    @Override
    public List<Book> findWithGreaterPages(int pages) throws BookNotFoundException {
        List<Book> books = bookRepositoryCustom.findBooksWithMorePagesThan(pages);
        if(books.isEmpty()){
            throw new BookNotFoundException("Не найдено ни одной книги с pagesCount>%d".formatted(pages));
        }
        return books;
    }

    @Override
    public long getBooksCount(){
        return bookRepository.count();
    }
}
