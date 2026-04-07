package ru.mihail.NauJavaProject.exception;

/**
 * Исключение, возникающее при неудачной попытке поиска объекта
 */
public class NotFoundException extends Exception{
    public NotFoundException(String message){
        super(message);
    }
}
