package ru.mihail.NauJavaProject.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mihail.NauJavaProject.dto.PersonCreateRequest;
import ru.mihail.NauJavaProject.model.Person;
import ru.mihail.NauJavaProject.repository.PersonRepository;
import ru.mihail.NauJavaProject.service.PersonService;

/**
 * Сервис для получения {@link Person}
 */
@Service
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public PersonServiceImpl(PersonRepository personRepository, PasswordEncoder passwordEncoder) {
        this.personRepository = personRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Person getByName(String name) {
        return personRepository.findByName(name)
                .orElse(null);
    }

    @Override
    @Transactional
    public Person create(PersonCreateRequest personCreateRequest) {
        Person person = new Person();
        person.setName(personCreateRequest.name());
        person.setSurname(personCreateRequest.surname());
        person.setPassword(passwordEncoder.encode(personCreateRequest.password()));
        return personRepository.save(person);
    }

    @Override
    public long getPersonsCount() {
        return personRepository.count();
    }
}
