package ru.mihail.NauJavaProject.service.impl;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.mihail.NauJavaProject.exception.BookNotFoundException;
import ru.mihail.NauJavaProject.model.Book;
import ru.mihail.NauJavaProject.repository.BookRepository;
import ru.mihail.NauJavaProject.repository.impl.BookRepositoryImpl;

import java.util.List;

/**
 * Тесты для проверки функционала {@link BookServiceImpl}
 */
@ExtendWith(MockitoExtension.class)
class BookServiceImplTest {

    @Mock
    private BookRepository bookRepository;
    @Mock
    private BookRepositoryImpl bookRepositoryImpl;
    @InjectMocks
    private BookServiceImpl bookService;

    /**
     * Тестирование положительного сценария поиска книги по названию
     */
    @Test
    void testFindByTitle() throws BookNotFoundException {
        String title = "title";

        Book book = new Book();
        book.setTitle(title);

        Mockito.when(bookRepositoryImpl.findByTitle(title))
                .thenReturn(List.of(book));

        List<Book> result = bookService.findByTitle(title);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals(title, result.getFirst().getTitle());
        Mockito.verify(bookRepositoryImpl)
                .findByTitle(title);
    }

    /**
     * Тестирование негативного сценария поиска книги по названию
     */
    @Test
    void testFindByTitleNotFound() {
        String title = "title";

        Mockito.when(bookRepositoryImpl.findByTitle(title))
                .thenReturn(List.of());

        BookNotFoundException ex = Assertions.assertThrows(
                BookNotFoundException.class, () -> bookService.findByTitle(title));

        Assertions.assertEquals(
                "Не найдено ни одной книги с title=title", ex.getMessage());
        Mockito.verify(bookRepositoryImpl)
                .findByTitle(title);
    }

    /**
     * Тестирование положительного сценария поиска книги,
     * количество страниц которой больше заданного
     */
    @Test
    void testFindWithGreaterPages() throws BookNotFoundException {
        int minimumPagesCount = 300;
        int pagesCount = 600;

        Book book = new Book();
        book.setPagesCount(pagesCount);

        Mockito.when(bookRepositoryImpl.findBooksWithMorePagesThan(minimumPagesCount))
                .thenReturn(List.of(book));

        List<Book> result = bookService.findWithGreaterPages(minimumPagesCount);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals(pagesCount, result.getFirst().getPagesCount());
        Mockito.verify(bookRepositoryImpl)
                .findBooksWithMorePagesThan(minimumPagesCount);
    }

    /**
     * Тестирование негативного сценария поиска книги,
     * количество страниц которой больше заданного
     */
    @Test
    void testFindWithGreaterPagesNotFound(){
        int pagesCount = 300;

        Mockito.when(bookRepositoryImpl.findBooksWithMorePagesThan(pagesCount))
                .thenReturn(List.of());

        BookNotFoundException ex = Assertions.assertThrows(
                BookNotFoundException.class, () -> bookService.findWithGreaterPages(pagesCount));

        Assertions.assertEquals(
                "Не найдено ни одной книги с pagesCount>%d".formatted(pagesCount), ex.getMessage());
        Mockito.verify(bookRepositoryImpl)
                .findBooksWithMorePagesThan(pagesCount);
    }

    /**
     * Тестирование получения количества сущностей книг в БД
     */
    @Test
    void testGetBooksCount(){
        long booksCount = 300L;

        Mockito.when(bookRepository.count())
                .thenReturn(booksCount);

        Assertions.assertEquals(booksCount, bookService.getBooksCount());
        Mockito.verify(bookRepository)
                .count();
    }
}