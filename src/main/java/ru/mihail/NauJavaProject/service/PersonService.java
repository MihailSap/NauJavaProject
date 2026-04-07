package ru.mihail.NauJavaProject.service;

import ru.mihail.NauJavaProject.dto.PersonCreateRequest;
import ru.mihail.NauJavaProject.model.Person;

/**
 * Сервис для работы с сущностью {@link Person}
 */
public interface PersonService {

    /**
     * Получение {@link Person} по полю {@code name}
     */
    Person getByName(String name);

    /**
     * Создание нового {@link Person}
     */
    Person create(PersonCreateRequest personCreateRequest);

    /**
     * Получение количества зарегистрированных пользователей
     */
    long getPersonsCount();
}
