package ru.mihail.NauJavaProject.exception;

import ru.mihail.NauJavaProject.model.Person;

/**
 * Исключение, возникающее при неудачной попытке поиска {@link Person}
 */
public class PersonNotFoundException extends NotFoundException{
    public PersonNotFoundException(String message){
        super(message);
    }
}
