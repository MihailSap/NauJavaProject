package ru.mihail.NauJavaProject.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.mihail.NauJavaProject.model.Book;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends CrudRepository<Book, Long> {

    Optional<Book> findByTitle(String title);

    @Query("FROM Book WHERE pagesCount > :pages")
    List<Book> findBooksWithMorePagesThan(int pages);
}
