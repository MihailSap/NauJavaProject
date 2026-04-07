package ru.mihail.NauJavaProject.model;

/**
 * Результат выполнения асинхронной операции над сущностью
 * @param count количество объектов сущности в БД
 * @param time время, потраченное на подсчёт
 */
public record EntityReportData(long count, long time) {
}
