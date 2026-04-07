package ru.mihail.NauJavaProject.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mihail.NauJavaProject.exception.ReportNotFoundException;
import ru.mihail.NauJavaProject.model.*;
import ru.mihail.NauJavaProject.repository.ReportRepository;
import ru.mihail.NauJavaProject.service.BookService;
import ru.mihail.NauJavaProject.service.PersonService;
import ru.mihail.NauJavaProject.service.ReportService;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * Реализация интерфейса {@link ReportService}
 */
@Service
public class ReportServiceImpl implements ReportService {

    private final ReportRepository reportRepository;
    private final PersonService personService;
    private final BookService bookService;

    @Autowired
    public ReportServiceImpl(ReportRepository reportRepository, PersonService personService, BookService bookService) {
        this.reportRepository = reportRepository;
        this.personService = personService;
        this.bookService = bookService;
    }

    @Transactional(readOnly = true)
    @Override
    public String getContent(Long id) throws ReportNotFoundException {
        Report report = getById(id);
        if(!Status.COMPLETED.equals(report.getStatus())){
            return "Отчёт ещё не сформирован";
        }
        return report.getContent();
    }

    @Transactional
    @Override
    public Long create() {
        Report report = new Report();
        report.setStatus(Status.CREATED);
        return reportRepository.save(report).getId();
    }

    @Transactional
    @Override
    public void generateAsync(Long id) throws ReportNotFoundException {
        Report report = getById(id);
        try{
            long startTime = System.currentTimeMillis();

            CompletableFuture<EntityReportData> entityReportDataPerson = supplyAsyncWithExecuteTime(personService::getPersonsCount);
            CompletableFuture<EntityReportData> entityReportDataBook = supplyAsyncWithExecuteTime(bookService::getBooksCount);

            EntityReportData entityReportDataPersonResult = entityReportDataPerson.join();
            EntityReportData entityReportDataBookResult = entityReportDataBook.join();

            long endTime = System.currentTimeMillis() - startTime;

            updateWithCompleted(report, createHtmlContent(
                    endTime, entityReportDataPersonResult, entityReportDataBookResult));
        } catch (Exception e){
            updateWithError(report);
            System.out.println(e.getMessage());
        }
    }

    /**
     * Получение {@link Report} по его {@code id}
     */
    private Report getById(Long id) throws ReportNotFoundException {
        return reportRepository.findById(id)
                .orElseThrow(() -> new ReportNotFoundException("Отчёт с id=%s не найден".formatted(id)));
    }

    /**
     * Асинхронное выполнение операции с подсчётом времени
     */
    private CompletableFuture<EntityReportData> supplyAsyncWithExecuteTime(Supplier<Long> supplier) {
        return CompletableFuture.supplyAsync(() -> {
            long startTime = System.currentTimeMillis();
            long count = supplier.get();
            return new EntityReportData(count, System.currentTimeMillis() - startTime);
        });
    }

    /**
     * Обновление завершённого {@link Report}
     */
    private void updateWithCompleted(Report report, String content){
        report.setContent(content);
        report.setStatus(Status.COMPLETED);
        reportRepository.save(report);
    }

    /**
     * Обновление {@link Report} с ошибкой
     */
    private void updateWithError(Report report){
        report.setStatus(Status.ERROR);
        reportRepository.save(report);
    }

    /**
     * Формирование HTML строки с содержимым отчёта
     */
    private String createHtmlContent(long generateResultTime, EntityReportData person, EntityReportData book){
        return """
                    <!DOCTYPE html>
                    <html lang="en">
                    <head>
                        <title>Отчёт</title>
                    </head>
                    <body>
                    <table>
                        <b>На формирование отчёта потрачено %s миллисекунд</b>
                        <tr>
                            <th>Сущность</th>
                            <th>Количество</th>
                            <th>Время подсчёта (миллисекунды)</th>
                        </tr>
                        <tr>
                            <td>Person</td>
                            <td>%s</td>
                            <td>%s</td>
                        </tr>
                        <tr>
                            <td>Book</td>
                            <td>%s</td>
                            <td>%s</td>
                        </tr>
                    </table>
                    </body>
                    </html>
                    """.formatted(
                            generateResultTime, person.count(), person.time(), book.count(), book.time());
    }
}
