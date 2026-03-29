package ru.mihail.NauJavaProject.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.mihail.NauJavaProject.model.Person;

import java.util.Optional;

/**
 * Репозиторий для работы с сущностью {@link Person}
 */
@RepositoryRestResource
public interface PersonRepository extends CrudRepository<Person, Long> {

    /**
     * Получение {@link Person} по имени
     */
    Optional<Person> findByName(String name);
}
