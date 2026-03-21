package ru.mihail.NauJavaProject.service;

/**
 * Сервис для работы с книгами и отзывами на них
 */
public interface BookReviewService {

    /**
     * Удаление книги с отзывами
     */
    void deleteBookWithReviews(Long bookId);
}
