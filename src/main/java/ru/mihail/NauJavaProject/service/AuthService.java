package ru.mihail.NauJavaProject.service;

import jakarta.servlet.http.HttpSession;
import ru.mihail.NauJavaProject.model.Person;

/**
 * Интерфейс с методами для аутентифицированных пользователей
 */
public interface AuthService {

    /**
     * Выход из аккаунта
     */
    void logout(HttpSession session);

    /**
     * Получение аутентифицированного пользователя
     */
    Person getAuthenticatedPerson();
}
