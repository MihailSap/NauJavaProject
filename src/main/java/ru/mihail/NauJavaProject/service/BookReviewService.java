package ru.mihail.NauJavaProject.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;
import ru.mihail.NauJavaProject.model.Review;
import ru.mihail.NauJavaProject.repository.BookRepository;
import ru.mihail.NauJavaProject.repository.ReviewRepository;

import java.util.List;

@Service
public class BookReviewService {

    private final BookRepository bookRepository;
    private final ReviewRepository reviewRepository;
    private final PlatformTransactionManager transactionManager;

    @Autowired
    public BookReviewService(
            BookRepository bookRepository, ReviewRepository reviewRepository, PlatformTransactionManager transactionManager) {
        this.bookRepository = bookRepository;
        this.reviewRepository = reviewRepository;
        this.transactionManager = transactionManager;
    }

    public void deleteBookWithReviews(Long bookId){
        TransactionStatus status = transactionManager.getTransaction(new DefaultTransactionDefinition());
        try{
            List<Review> reviews = reviewRepository.findByBookId(bookId);
            for (Review review : reviews) {
                reviewRepository.delete(review);
            }

            bookRepository.deleteById(bookId);

            transactionManager.commit(status);
        } catch (DataAccessException e) {
            transactionManager.rollback(status);
            throw e;
        }
    }
}
