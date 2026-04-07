package ru.mihail.NauJavaProject.exception;

import ru.mihail.NauJavaProject.model.Report;

/**
 * Исключение, возникающее при неудачной попытке поиска {@link Report}
 */
public class ReportNotFoundException extends NotFoundException{
    public ReportNotFoundException(String message) {
        super(message);
    }
}
