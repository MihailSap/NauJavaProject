package ru.mihail.NauJavaProject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.mihail.NauJavaProject.exception.ReportNotFoundException;
import ru.mihail.NauJavaProject.service.ReportService;
import ru.mihail.NauJavaProject.model.Report;

/**
 * Контроллер для работы с {@link Report}
 */
@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportService reportService;

    @Autowired
    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    /**
     * Создание и запуск формирования содержимого {@link Report}
     */
    @PostMapping
    public Long createAndGenerateReport() throws ReportNotFoundException {
        Long reportId = reportService.create();
        reportService.generateAsync(reportId);
        return reportId;
    }

    /**
     * Получение содержимого {@link Report} по его {@code id}
     */
    @GetMapping("/{id}")
    public String getContent(@PathVariable("id") Long id) throws ReportNotFoundException {
        return reportService.getContent(id);
    }
}
