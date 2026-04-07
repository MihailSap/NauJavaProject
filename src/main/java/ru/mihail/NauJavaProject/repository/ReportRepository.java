package ru.mihail.NauJavaProject.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.mihail.NauJavaProject.model.Report;

import java.util.Optional;

/**
 * Сервис для работы с сущностью {@link Report}
 */
@RepositoryRestResource
public interface ReportRepository extends CrudRepository<Report, Integer> {

    /**
     * Получение {@link Report} по {@code id}
     */
    Optional<Report> findById(Long id);
}
