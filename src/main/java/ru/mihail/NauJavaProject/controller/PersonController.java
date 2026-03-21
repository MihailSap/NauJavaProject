package ru.mihail.NauJavaProject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.mihail.NauJavaProject.model.Person;
import ru.mihail.NauJavaProject.service.PersonService;

/**
 * Контроллер для получения {@link Person}
 */
@Controller
@RequestMapping("/persons")
public class PersonController {

    private final PersonService personService;

    @Autowired
    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    /**
     * Отображение всех {@link Person} на HTML странице
     */
    @GetMapping("/list")
    public String getAllPersons(Model model){
        Iterable<Person> persons = personService.getAllPersons();
        model.addAttribute("persons", persons);
        return "personList";
    }
}
