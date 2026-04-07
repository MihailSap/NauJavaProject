package ru.mihail.NauJavaProject.dto;

import ru.mihail.NauJavaProject.model.Person;

/**
 * Сокращенный DTO {@link Person}
 */
public record PersonResponse(
        Long id,
        String name,
        String surname
) {
}
