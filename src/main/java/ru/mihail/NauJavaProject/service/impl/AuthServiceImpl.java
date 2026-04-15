package ru.mihail.NauJavaProject.service.impl;

import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import ru.mihail.NauJavaProject.model.Person;
import ru.mihail.NauJavaProject.security.UserDetailsImpl;
import ru.mihail.NauJavaProject.service.AuthService;

/**
 * Сервис для работы с аутентифицированным пользователем
 */
@Service
public class AuthServiceImpl implements AuthService {

    @Override
    public void logout(HttpSession session){
        session.invalidate();
        SecurityContextHolder.clearContext();
    }

    @Override
    public Person getAuthenticatedPerson(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        return userDetails.getPerson();
    }
}
