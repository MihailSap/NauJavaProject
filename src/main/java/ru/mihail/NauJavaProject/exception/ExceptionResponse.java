package ru.mihail.NauJavaProject.exception;

/**
 * Данные об исключении для ответа
 */
public class ExceptionResponse {

    /**
     * Сообщение об ошибке
     */
    private final String message;

    private ExceptionResponse(String message) {
        this.message = message;
    }

    /**
     * Создание {@link ExceptionResponse} на основе исключения
     */
    public static ExceptionResponse create(Throwable e) {
        return new ExceptionResponse(e.getMessage());
    }

    /**
     * Создание {@link ExceptionResponse} с указанным сообщением
     */
    public static ExceptionResponse create(String message) {
        return new ExceptionResponse(message);
    }

    public String getMessage() {
        return message;
    }
}
