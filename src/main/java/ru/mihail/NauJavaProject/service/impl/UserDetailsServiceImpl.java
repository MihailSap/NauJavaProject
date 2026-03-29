package ru.mihail.NauJavaProject.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ru.mihail.NauJavaProject.model.Person;
import ru.mihail.NauJavaProject.security.UserDetailsImpl;
import ru.mihail.NauJavaProject.service.PersonService;

/**
 * Реализация интерфейса {@link UserDetailsService}
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final PersonService personService;

    @Autowired
    public UserDetailsServiceImpl(PersonService personService) {
        this.personService = personService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Person person = personService.getByName(username);
        if(person == null){
            throw new UsernameNotFoundException("Пользователь с name=%s не найден".formatted(username));
        }

        return new UserDetailsImpl(person);
    }
}
