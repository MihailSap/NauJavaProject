package ru.mihail.NauJavaProject.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.mihail.NauJavaProject.model.Review;

import java.util.List;

/**
 * Репозиторий для работы с сущностью {@link Review}
 */
@RepositoryRestResource
public interface ReviewRepository extends CrudRepository<Review, Long> {

    /**
     * Поиск {@link Review} с указанным {@code bookId}
     */
    List<Review> findByBookId(Long bookId);
}
