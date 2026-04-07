package ru.mihail.NauJavaProject.dto;

import java.util.Date;

/**
 * Сокращенный DTO книги.
 * Не включает в себя информацию о бронировании, отзывах, категориях и избранном
 */
public record BookShortResponse(Long id, String title, int pagesCount, Date publicationDate) {
}
