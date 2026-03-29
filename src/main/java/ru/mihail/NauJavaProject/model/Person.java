package ru.mihail.NauJavaProject.model;

import jakarta.persistence.*;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * Сущность пользователя
 */
@Entity
@Table(name = "person")
public class Person extends BaseEntity {

    /**
     * Имя
     */
    private String name;

    /**
     * Фамилия
     */
    private String surname;

    /**
     * Дата рождения
     */
    private Date birthDate;

    /**
     * Пароль
     */
    private String password;

    /**
     * Роль
     */
    private Role role = Role.USER;

    /**
     * Отзывы
     */
    @OneToMany(mappedBy = "person")
    private Set<Review> reviews = new HashSet<>();

    /**
     * Забронированные книги
     */
    @OneToMany(mappedBy = "person")
    private Set<Rent> rents = new HashSet<>();

    /**
     * Избранные книги
     */
    @OneToMany(mappedBy = "person")
    private Set<Favourite> favourites = new HashSet<>();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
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

    public Role getRole() {
        return role;
    }

    public void setRole(Role roles) {
        this.role = roles;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
