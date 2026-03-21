package ru.mihail.NauJavaProject.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.mihail.NauJavaProject.model.Person;
import ru.mihail.NauJavaProject.repository.PersonRepository;
import ru.mihail.NauJavaProject.service.PersonService;

/**
 * Сервис для получения {@link Person}
 */
@Service
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    @Autowired
    public PersonServiceImpl(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    public Iterable<Person> getAllPersons() {
        return personRepository.findAll();
    }
}
