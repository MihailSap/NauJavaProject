package ru.mihail.NauJavaProject;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import ru.mihail.NauJavaProject.model.Book;
import ru.mihail.NauJavaProject.repository.BookRepository;
import ru.mihail.NauJavaProject.repository.impl.BookRepositoryImpl;

import java.util.List;

@SpringBootTest
@Transactional
public class BookRepositoryImplTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private BookRepositoryImpl bookRepositoryImpl;

    /**
     * Создание двух книг
     */
    void createBooks(){
        Book book1 = new Book();
        book1.setTitle("book1");
        book1.setPagesCount(300);
        bookRepository.save(book1);

        Book book2 = new Book();
        book2.setTitle("book2");
        book2.setPagesCount(500);
        bookRepository.save(book2);
    }

    /**
     * Удаление всех книг
     */
    void deleteBooks(){
        bookRepository.deleteAll();
    }

    /**
     * Проверка успешного сценария поиска по названию
     */
    @Test
    void testFindByTitleSuccess(){
        createBooks();

        List<Book> books = bookRepositoryImpl.findByTitle("book1");

        Assertions.assertEquals(books.size(), 1);
        Assertions.assertEquals(books.getFirst().getTitle(), "book1");

        deleteBooks();
    }

    /**
     * Проверка неуспешного сценария поиска по названию
     */
    @Test
    void testFindByTitleFailure(){
        createBooks();
        List<Book> books = bookRepositoryImpl.findByTitle("not-book");

        Assertions.assertTrue(books.isEmpty());
        deleteBooks();
    }

    /**
     * Проверка успешного сценария поиска книги, количество страниц которой больше указанного
     */
    @Test
    void testFindBooksWithMorePagesThanSuccess(){
        createBooks();
        List<Book> books = bookRepositoryImpl.findBooksWithMorePagesThan(300);

        Assertions.assertEquals(books.size(), 1);
        Assertions.assertEquals(books.getFirst().getTitle(), "book2");
        deleteBooks();
    }

    /**
     * Проверка неуспешного сценария поиска книги, количество страниц которой больше указанного
     */
    @Test
    void testFindBooksWithMorePagesThanFailure(){
        createBooks();
        List<Book> books = bookRepositoryImpl.findBooksWithMorePagesThan(700);

        Assertions.assertTrue(books.isEmpty());
        deleteBooks();
    }
}
