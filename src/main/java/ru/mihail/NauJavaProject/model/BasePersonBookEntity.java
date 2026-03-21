package ru.mihail.NauJavaProject.model;

import jakarta.persistence.*;

/**
 * Базовый класс для сущностей с составным идентификатором
 */
@MappedSuperclass
public class BasePersonBookEntity {

    /**
     * Составной идентификатор
     */
    @EmbeddedId
    private PersonBookId id;

    /**
     * Пользователь
     */
    @ManyToOne
    @MapsId("personId")
    @JoinColumn(name = "person_id")
    private Person person;

    /**
     * Книга
     */
    @ManyToOne
    @MapsId("bookId")
    @JoinColumn(name = "book_id")
    private Book book;

    public PersonBookId getId() {
        return id;
    }

    public void setId(PersonBookId id) {
        this.id = id;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }
}
