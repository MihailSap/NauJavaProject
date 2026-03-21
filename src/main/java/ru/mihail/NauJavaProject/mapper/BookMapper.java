package ru.mihail.NauJavaProject.mapper;

import org.springframework.stereotype.Component;
import ru.mihail.NauJavaProject.dto.BookShortResponse;
import ru.mihail.NauJavaProject.model.Book;

import java.util.ArrayList;
import java.util.List;

/**
 * Маппер для преобразования {@link Book}
 */
@Component
public class BookMapper {

    /**
     * Преобразование из {@code List<Book>} в {@code List<BookShortResponse>}
     */
    public List<BookShortResponse> mapToBookShortResponseList(List<Book> books) {
        List<BookShortResponse> bookShortResponses = new ArrayList<>();
        for (Book book : books) {
            bookShortResponses.add(mapToBookShortResponse(book));
        }
        return bookShortResponses;
    }

    /**
     * Преобразование из {@link Book} в {@link BookShortResponse}
     */
    public BookShortResponse mapToBookShortResponse(Book book) {
        return new BookShortResponse(
                book.getId(),
                book.getTitle(),
                book.getPagesCount(),
                book.getPublicationDate()
        );
    }
}
