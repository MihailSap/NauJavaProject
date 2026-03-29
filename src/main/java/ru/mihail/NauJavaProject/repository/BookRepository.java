package ru.mihail.NauJavaProject.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.mihail.NauJavaProject.model.Book;

import java.util.List;
import java.util.Optional;

/**
 * Репозиторий для работы с сущностью {@link Book}
 */
@RepositoryRestResource
public interface BookRepository extends CrudRepository<Book, Long> {

    /**
     * Поиск книги по названию
     */
    Optional<Book> findByTitle(String title);

    /**
     * Поиск книг, количество страниц которых больше указанного
     */
    @Query("FROM Book WHERE pagesCount > :pages")
    List<Book> findBooksWithMorePagesThan(int pages);
}
