package ru.mihail.NauJavaProject.mapper;

import org.springframework.stereotype.Component;
import ru.mihail.NauJavaProject.dto.PersonResponse;
import ru.mihail.NauJavaProject.model.Person;

/**
 * Маппер для преобразования {@link Person}
 */
@Component
public class PersonMapper {

    /**
     * Преобразование {@link Person} в {@link PersonResponse}
     */
    public PersonResponse mapToPersonResponse(Person person) {
        return new PersonResponse(
                person.getId(),
                person.getName(),
                person.getSurname()
        );
    }
}
