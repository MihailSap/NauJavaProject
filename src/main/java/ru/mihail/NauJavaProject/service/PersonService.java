package ru.mihail.NauJavaProject.service;

import ru.mihail.NauJavaProject.model.Person;

/**
 * Сервис для работы с сущностью {@link Person}
 */
public interface PersonService {

    /**
     * Получение всех {@link Person}
     */
    Iterable<Person> getAllPersons();
}
