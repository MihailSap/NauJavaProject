package ru.mihail.NauJavaProject.dto;

import ru.mihail.NauJavaProject.model.Person;

/**
 * DTO для создания {@link Person}
 */
public record PersonCreateRequest(
        String name,
        String surname,
        String password
) {
}
