package ru.mihail.NauJavaProject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.mihail.NauJavaProject.dto.PersonCreateRequest;
import ru.mihail.NauJavaProject.dto.PersonResponse;
import ru.mihail.NauJavaProject.exception.PersonNotFoundException;
import ru.mihail.NauJavaProject.mapper.PersonMapper;
import ru.mihail.NauJavaProject.model.Person;
import ru.mihail.NauJavaProject.service.PersonService;

/**
 * Контроллер для получения {@link Person}
 */
@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonService personService;
    private final PersonMapper personMapper;

    @Autowired
    public PersonController(PersonService personService, PersonMapper personMapper) {
        this.personService = personService;
        this.personMapper = personMapper;
    }

    /**
     * Получение {@link Person} по {@code name}
     */
    @GetMapping
    public PersonResponse getPersonByName(
            @RequestParam("name") String name
    ) throws PersonNotFoundException {
        Person person = personService.getByName(name);
        if(person == null){
            throw new PersonNotFoundException("Пользователь с name=%s не найден".formatted(name));
        }
        return personMapper.mapToPersonResponse(person);
    }

    /**
     * Создание {@link Person}
     */
    @PostMapping
    public PersonResponse createPerson(@RequestBody PersonCreateRequest personCreateRequest){
        Person person = personService.create(personCreateRequest);
        return personMapper.mapToPersonResponse(person);
    }
}
