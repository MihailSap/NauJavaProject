package ru.mihail.NauJavaProject.service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.mihail.NauJavaProject.config.AppPropertiesConfig;
import ru.mihail.NauJavaProject.model.Book;
import ru.mihail.NauJavaProject.exception.BookAlreadyExistsException;
import ru.mihail.NauJavaProject.exception.BookNotFoundException;
import ru.mihail.NauJavaProject.repository.BookRepository;

@Service
public class BookServiceImpl implements BookService {

    private final AppPropertiesConfig appPropertiesConfig;

    private final BookRepository bookRepository;

    @Autowired
    public BookServiceImpl(AppPropertiesConfig appPropertiesConfig, BookRepository bookRepository) {
        this.appPropertiesConfig = appPropertiesConfig;
        this.bookRepository = bookRepository;
    }

    @PostConstruct
    public void init(){
        System.out.printf("Название приложения: %s\n", appPropertiesConfig.getAppName());
        System.out.printf("Версия приложения: %s\n", appPropertiesConfig.getAppVersion());
    }

    @Override
    public void createBook(Long id, String title, int pagesCount) throws BookAlreadyExistsException {
        Book book = new Book();
        book.setId(id);
        book.setTitle(title);
        book.setPagesCount(pagesCount);
        bookRepository.create(book);
    }

    @Override
    public Book findById(Long id) throws BookNotFoundException {
        return bookRepository.read(id);
    }

    @Override
    public void deleteById(Long id) throws BookNotFoundException {
        bookRepository.delete(id);
    }

    @Override
    public void updateTitle(Long id, String newTitle) throws BookNotFoundException {
        Book book = bookRepository.read(id);
        book.setTitle(newTitle);
        bookRepository.update(book);
    }

    @Override
    public void updatePagesCount(Long id, int newPagesCount) throws BookNotFoundException {
        Book book = bookRepository.read(id);
        book.setPagesCount(newPagesCount);
        bookRepository.update(book);
    }
}
