package ru.mihail.NauJavaProject.controller;

import io.restassured.RestAssured;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;
import ru.mihail.NauJavaProject.dto.PersonCreateRequest;
import ru.mihail.NauJavaProject.model.Book;
import ru.mihail.NauJavaProject.repository.BookRepository;
import ru.mihail.NauJavaProject.repository.PersonRepository;
import ru.mihail.NauJavaProject.service.PersonService;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

/**
 * Автотесты на эндпоинты {@link BookController} с использованием RestAssured
 */
@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BookControllerTest {

    @LocalServerPort
    private int port;
    @Autowired
    private PersonRepository personRepository;
    @Autowired
    private PersonService personService;
    @Autowired
    private BookRepository bookRepository;
    private String sessionId;
    private static final String PERSON_NAME = "name";
    private static final String PERSON_SURNAME = "surname";
    private static final String PERSON_PASSWORD = "password";
    private static final String BOOK_TITLE = "title";
    private static final int BOOK_PAGES_COUNT = 600;

    @BeforeEach
    void setUp() {
        RestAssured.port = port;

        Book book = new Book();
        book.setTitle("title");
        book.setPagesCount(600);
        bookRepository.save(book);

        personService.create(new PersonCreateRequest(PERSON_NAME, PERSON_SURNAME, PERSON_PASSWORD));

        sessionId = given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("name", PERSON_NAME)
                .formParam("password", PERSON_PASSWORD)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(302)
                .extract()
                .cookie("JSESSIONID");
    }

    @AfterEach
    void tearDown(){
        bookRepository.deleteAll();
        personRepository.deleteAll();
    }

    /**
     * Тестирование положительного сценария поиска книги по названию
     */
    @Test
    void testFindBookByTitle() {
        given()
                .cookie("JSESSIONID", sessionId)
                .param("title", BOOK_TITLE)
                .when()
                .get("/books/by-title")
                .then()
                .log().body()
                .statusCode(200)
                .body("[0].title", equalTo(BOOK_TITLE))
                .body("[0].pagesCount", equalTo(BOOK_PAGES_COUNT));
    }

    /**
     * Тестирование негативного сценария поиска книги по названию
     */
    @Test
    void testFindBookByTitleNotFound(){
        given()
                .cookie("JSESSIONID", sessionId)
                .accept("application/json")
                .param("title", "title2")
                .when()
                .get("/books/by-title")
                .then()
                .statusCode(404)
                .body("message", equalTo("Не найдено ни одной книги с title=title2"));
    }

    /**
     * Тестирование положительного сценария поиска книги,
     * количество страниц которой больше заданного
     */
    @Test
    void testFindBooksWithGreaterPagesCount(){
        given()
                .cookie("JSESSIONID", sessionId)
                .accept("application/json")
                .param("pagesCount", 300)
                .when()
                .get("/books/by-pages-count")
                .then()
                .log().body()
                .statusCode(200)
                .body("[0].title", equalTo(BOOK_TITLE))
                .body("[0].pagesCount", equalTo(BOOK_PAGES_COUNT));
    }

    /**
     * Тестирование негативного сценария поиска книги,
     * количество страниц которой больше заданного
     */
    @Test
    void testFindBooksWithGreaterPagesCountNotFound(){
        given()
                .cookie("JSESSIONID", sessionId)
                .accept("application/json")
                .param("pagesCount", 100000)
                .when()
                .get("/books/by-pages-count")
                .then()
                .statusCode(404)
                .body("message", equalTo("Не найдено ни одной книги с pagesCount>100000"));
    }
}