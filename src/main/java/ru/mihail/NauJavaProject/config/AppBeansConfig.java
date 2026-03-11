package ru.mihail.NauJavaProject.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.mihail.NauJavaProject.model.Book;

import java.util.*;

@Configuration
public class AppBeansConfig {

    @Bean
    public Map<Long, Book> booksStorage(){
        return new HashMap<>();
    }
}
