package ru.mihail.NauJavaProject.model;

import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

/**
 * Составной идентификатор
 */
@Embeddable
public class PersonBookId implements Serializable {

    /**
     * ID пользователя
     */
    private Long personId;

    /**
     * ID книги
     */
    private Long bookId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PersonBookId that = (PersonBookId) o;
        return Objects.equals(personId, that.personId) && Objects.equals(bookId, that.bookId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(personId, bookId);
    }
}
