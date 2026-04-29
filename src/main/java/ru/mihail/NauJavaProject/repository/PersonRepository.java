package ru.mihail.NauJavaProject.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.mihail.NauJavaProject.model.Person;

@Repository
public interface PersonRepository extends CrudRepository<Person, Long> {
}
