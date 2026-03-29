package ru.mihail.NauJavaProject.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.mihail.NauJavaProject.dto.PersonCreateRequest;
import ru.mihail.NauJavaProject.model.Person;
import ru.mihail.NauJavaProject.service.AuthService;
import ru.mihail.NauJavaProject.service.PersonService;

/**
 * Контроллер для регистрации и входа пользователя
 */
@Controller
@RequestMapping("/auth")
public class AuthController {

    private final PersonService personService;
    private final AuthService authService;

    @Autowired
    public AuthController(PersonService personService, AuthService authService) {
        this.personService = personService;
        this.authService = authService;
    }

    /**
     * Отображение страницы регистрации
     */
    @GetMapping("/register")
    public String registerTemplate(){
        return "auth/register";
    }

    /**
     * Регистрация нового пользователя
     */
    @PostMapping("/register")
    public String register(Model model, PersonCreateRequest request){
        try{
            personService.create(request);
            return "redirect:/auth/login";
        } catch (Exception e){
            model.addAttribute("message", "Ошибка при регистрации");
            return "auth/register";
        }
    }

    /**
     * Отображение страницы входа
     */
    @GetMapping("/login")
    public String loginTemplate(){
        return "auth/login";
    }

    /**
     * Отображение страницы с информацией об авторизованном пользователе
     */
    @GetMapping("/current-person")
    public String currentPerson(Model model){
        Person person = authService.getAuthenticatedPerson();
        model.addAttribute("person", person);
        return "auth/current-person";
    }

    /**
     * Выход из аккаунта
     */
    @PostMapping("/logout")
    public String logout(HttpSession session){
        authService.logout(session);
        return "redirect:/auth/login";
    }
}
