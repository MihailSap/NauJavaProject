package ru.mihail.NauJavaProject.model;

import jakarta.persistence.*;

/**
 * Сущность избранного
 */
@Entity
@Table(name = "favourite")
public class Favourite extends BasePersonBookEntity {
}
