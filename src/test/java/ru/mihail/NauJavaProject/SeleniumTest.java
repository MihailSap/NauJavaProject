package ru.mihail.NauJavaProject;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import ru.mihail.NauJavaProject.dto.PersonCreateRequest;
import ru.mihail.NauJavaProject.repository.PersonRepository;
import ru.mihail.NauJavaProject.service.PersonService;

import java.time.Duration;

/**
 * Автоматизированные UI тесты с использованием Selenium WebDriver
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@ActiveProfiles("test")
public class SeleniumTest {

    @Autowired
    private PersonRepository personRepository;
    @Autowired
    private PersonService personService;
    private WebDriver driver;
    private static final String BASE_AUTH_URL = "http://localhost:8080/auth";
    private static final String LOGIN_PATH = "/login";
    private static final String CURRENT_PERSON_PATH = "/current-person";
    private static final String PERSON_NAME = "name";
    private static final String PERSON_SURNAME = "surname";
    private static final String PERSON_PASSWORD = "password";

    @BeforeEach
    void setUp(){
        driver = new ChromeDriver();
        personService.create(new PersonCreateRequest(PERSON_NAME, PERSON_SURNAME, PERSON_PASSWORD));
    }

    @AfterEach
    void tearDown(){
        driver.quit();
        personRepository.deleteAll();
    }

    /**
     * Тестирование успешного входа в приложение
     */
    @Test
    void testLogin(){
        driver.get(BASE_AUTH_URL + LOGIN_PATH);

        WebElement name = driver.findElement(By.id("name"));
        name.sendKeys(PERSON_NAME);

        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys(PERSON_PASSWORD);

        WebElement submitButton = driver.findElement(By.id("login-button"));
        submitButton.click();

        Assertions.assertEquals(BASE_AUTH_URL + CURRENT_PERSON_PATH, driver.getCurrentUrl());
        Assertions.assertEquals(PERSON_NAME, driver.findElement(By.id("name")).getText());
        Assertions.assertEquals(PERSON_SURNAME, driver.findElement(By.id("surname")).getText());
    }

    /**
     * Тестирование выхода из приложения
     */
    @Test
    void testLogout(){
        driver.get(BASE_AUTH_URL + LOGIN_PATH);

        WebElement name = driver.findElement(By.id("name"));
        name.sendKeys(PERSON_NAME);

        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys(PERSON_PASSWORD);

        WebElement submitButton = driver.findElement(By.id("login-button"));
        submitButton.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement logoutButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("logout-button"))
        );
        logoutButton.click();

        wait.until(ExpectedConditions.urlToBe(BASE_AUTH_URL + LOGIN_PATH));

        Assertions.assertEquals(BASE_AUTH_URL + LOGIN_PATH, driver.getCurrentUrl());
        Assertions.assertEquals("Нет аккаунта?", driver.findElement(By.id("description")).getText());
    }
}
