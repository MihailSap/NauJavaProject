package ru.mihail.NauJavaProject.repository;

import ru.mihail.NauJavaProject.exception.BookAlreadyExistsException;
import ru.mihail.NauJavaProject.exception.BookNotFoundException;

public interface CrudRepository<T, ID> {

    void create(T entity) throws BookAlreadyExistsException;

    T read(ID id) throws BookNotFoundException;

    void update(T entity) throws BookNotFoundException;

    void delete(ID id) throws BookNotFoundException;
}
