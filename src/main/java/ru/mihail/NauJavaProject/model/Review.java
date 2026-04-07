package ru.mihail.NauJavaProject.model;

import jakarta.persistence.*;

import java.util.Date;

/**
 * Сущность отзыва
 */
@Entity
@Table(name = "review")
public class Review extends BasePersonBookEntity{

    /**
     * Рейтинг
     */
    private Integer rating;

    /**
     * Заголовок
     */
    private String title;

    /**
     * Тело отзыва
     */
    @Column(columnDefinition = "text")
    private String body;

    /**
     * Дата создания отзыва
     */
    private Date createDate;

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }
}
