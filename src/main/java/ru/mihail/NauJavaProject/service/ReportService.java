package ru.mihail.NauJavaProject.service;

import ru.mihail.NauJavaProject.exception.ReportNotFoundException;
import ru.mihail.NauJavaProject.model.Report;

/**
 * Сервис для работы с сущностью {@link Report}
 */
public interface ReportService {

    /**
     * Получение содержимого {@link Report} по его {@code id}
     */
    String getContent(Long id) throws ReportNotFoundException;

    /**
     * Создание {@link Report}
     */
    Long create();

    /**
     * Асинхронный метод, запускающий формирование содержимого {@link Report}
     */
    void generateAsync(Long id) throws ReportNotFoundException;
}
