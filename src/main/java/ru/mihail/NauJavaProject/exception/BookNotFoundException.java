package ru.mihail.NauJavaProject.exception;

public class BookNotFoundException extends Exception{
    public BookNotFoundException(long id){
        super(String.format("Книга с id=%d не найдена", id));
    }
}
