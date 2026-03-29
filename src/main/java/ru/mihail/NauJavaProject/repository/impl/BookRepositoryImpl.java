package ru.mihail.NauJavaProject.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.mihail.NauJavaProject.model.Book;
import ru.mihail.NauJavaProject.repository.BookRepositoryCustom;

import java.util.List;

/**
 * Реализация {@link BookRepositoryCustom}.
 * Включает в себя работу с Criteria API
 */
@Repository
public class BookRepositoryImpl implements BookRepositoryCustom {

    private final EntityManager entityManager;

    @Autowired
    public BookRepositoryImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> findByTitle(String title) {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Book> criteriaQuery = criteriaBuilder.createQuery(Book.class);

        Root<Book> bookRoot = criteriaQuery.from(Book.class);
        Predicate namePredicate = criteriaBuilder.equal(bookRoot.get("title"), title);

        criteriaQuery.select(bookRoot).where(namePredicate);

        return entityManager.createQuery(criteriaQuery).getResultList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> findBooksWithMorePagesThan(int pages) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Book> criteriaQuery = cb.createQuery(Book.class);
        Root<Book> bookRoot = criteriaQuery.from(Book.class);

        criteriaQuery.select(bookRoot).where(cb.gt(bookRoot.get("pagesCount"), pages));

        return entityManager.createQuery(criteriaQuery).getResultList();
    }
}
