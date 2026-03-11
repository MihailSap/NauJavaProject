package ru.mihail.NauJavaProject.exception;

public class BookAlreadyExistsException extends Exception{
    public BookAlreadyExistsException(long id){
        super(String.format("Книга с id=%d уже существует", id));
    }
}
