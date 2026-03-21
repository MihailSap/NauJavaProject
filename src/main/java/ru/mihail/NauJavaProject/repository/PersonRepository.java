package ru.mihail.NauJavaProject.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.mihail.NauJavaProject.model.Person;

/**
 * Репозиторий для работы с сущностью {@link Person}
 */
@RepositoryRestResource
public interface PersonRepository extends CrudRepository<Person, Long> {
}
