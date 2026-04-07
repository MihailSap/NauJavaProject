package ru.mihail.NauJavaProject.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.mihail.NauJavaProject.model.Rent;

/**
 * Репозиторий для работы с сущностью {@link Rent}
 */
@RepositoryRestResource
public interface RentRepository extends CrudRepository<Rent, Long> {
}
