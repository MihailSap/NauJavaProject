package ru.mihail.NauJavaProject.model;

import jakarta.persistence.*;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * Сущность книги
 */
@Entity
@Table(name = "book")
public class Book extends BaseEntity {

    /**
     * Название
     */
    private String title;

    /**
     * Количество страниц
     */
    private int pagesCount;

    /**
     * Дата публикации
     */
    private Date publicationDate;

    /**
     * Отзывы на книгу
     */
    @OneToMany(mappedBy = "book")
    private Set<Review> reviews = new HashSet<>();

    /**
     * Информация о бронированиях
     */
    @OneToMany(mappedBy = "book")
    private Set<Rent> rents = new HashSet<>();

    /**
     * Информация о добавлении книги в избранное
     */
    @OneToMany(mappedBy = "book")
    private Set<Favourite> favourites = new HashSet<>();

    /**
     * Категории
     */
    @ManyToMany
    @JoinTable(
            name = "book_category",
            joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<Category> categories = new HashSet<>();

    /**
     * Добавление категории для книги
     */
    public void addCategory(Category category) {
        categories.add(category);
        category.getBooks().add(this);
    }

    /**
     * Удаление категории для книги
     */
    public void removeCategory(Category category) {
        categories.remove(category);
        category.getBooks().remove(this);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPagesCount() {
        return pagesCount;
    }

    public void setPagesCount(int pagesCount) {
        this.pagesCount = pagesCount;
    }

    public Set<Review> getReviews() {
        return reviews;
    }

    public void setReviews(Set<Review> reviews) {
        this.reviews = reviews;
    }

    public Set<Rent> getRents() {
        return rents;
    }

    public void setRents(Set<Rent> rents) {
        this.rents = rents;
    }

    public Set<Favourite> getFavourites() {
        return favourites;
    }

    public void setFavourites(Set<Favourite> favourites) {
        this.favourites = favourites;
    }

    public Date getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(Date publicationDate) {
        this.publicationDate = publicationDate;
    }

    public Set<Category> getCategories() {
        return categories;
    }

    public void setCategories(Set<Category> categories) {
        this.categories = categories;
    }
}
