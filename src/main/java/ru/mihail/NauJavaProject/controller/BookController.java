package ru.mihail.NauJavaProject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.mihail.NauJavaProject.dto.BookShortResponse;
import ru.mihail.NauJavaProject.exception.BookNotFoundException;
import ru.mihail.NauJavaProject.mapper.BookMapper;
import ru.mihail.NauJavaProject.model.Book;
import ru.mihail.NauJavaProject.service.BookService;

import java.util.List;

/**
 * Контроллер для получения {@link Book}
 */
@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final BookMapper bookMapper;

    @Autowired
    public BookController(BookService bookService, BookMapper bookMapper) {
        this.bookService = bookService;
        this.bookMapper = bookMapper;
    }

    /**
     * Получение книг по названию
     */
    @GetMapping("/by-title")
    public List<BookShortResponse> findBookByTitle(@RequestParam String title)
            throws BookNotFoundException {
        List<Book> books = bookService.findByTitle(title);
        return bookMapper.mapToBookShortResponseList(books);
    }

    /**
     * Получение книг, количество страниц которых больше заданного
     */
    @GetMapping("/by-pages-count")
    public List<BookShortResponse> findBooksWithGreaterPagesCount(@RequestParam int pagesCount)
            throws BookNotFoundException {
        List<Book> books = bookService.findWithGreaterPages(pagesCount);
        return bookMapper.mapToBookShortResponseList(books);
    }
}
