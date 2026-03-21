package ru.mihail.NauJavaProject.exception;

import ru.mihail.NauJavaProject.model.Book;

/**
 * Исключение, возникающее при неудачной попытке поиска {@link Book}
 */
public class BookNotFoundException extends Exception{
    public BookNotFoundException(String message){
        super(message);
    }
}
