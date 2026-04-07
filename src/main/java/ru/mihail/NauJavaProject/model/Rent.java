package ru.mihail.NauJavaProject.model;

import jakarta.persistence.*;

import java.util.Date;

/**
 * Сущность бронирования книги пользователем
 */
@Entity
@Table(name = "rent")
public class Rent extends BasePersonBookEntity{

    /**
     * Дата выдачи
     */
    private Date issuedAt;

    /**
     * Дата, до которой необходимо вернуть книгу
     */
    private Date returnDate;

    /**
     * Была ли возвращена книга
     */
    private Boolean isReturned;

    public Date getIssuedAt() {
        return issuedAt;
    }

    public void setIssuedAt(Date issuedAt) {
        this.issuedAt = issuedAt;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public Boolean getReturned() {
        return isReturned;
    }

    public void setReturned(Boolean returned) {
        isReturned = returned;
    }
}
