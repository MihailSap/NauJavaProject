package ru.mihail.NauJavaProject.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.mihail.NauJavaProject.model.Category;

/**
 * Репозиторий для работы с сущностью {@link Category}
 */
@RepositoryRestResource
public interface CategoryRepository extends CrudRepository<Category, Long> {
}
