package ru.mihail.NauJavaProject.model;

import jakarta.persistence.*;

/**
 * Сущность отчёта
 */
@Entity
@Table(name = "report")
public class Report extends BaseEntity{

    @Enumerated(EnumType.STRING)
    private Status status;

    /**
     * Содержимое отчёта
     */
    @Column(columnDefinition = "TEXT")
    private String content;

    public Report(Status status, String content) {
        this.status = status;
        this.content = content;
    }

    public Report() {}

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
