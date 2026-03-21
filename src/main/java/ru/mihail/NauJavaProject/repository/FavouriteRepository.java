package ru.mihail.NauJavaProject.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.mihail.NauJavaProject.model.Favourite;

/**
 * Репозиторий для работы с сущностью {@link Favourite}
 */
@RepositoryRestResource
public interface FavouriteRepository extends CrudRepository<Favourite, Long> {
}
