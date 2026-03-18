package ru.mihail.NauJavaProject.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.mihail.NauJavaProject.model.Category;

@Repository
public interface CategoryRepository extends CrudRepository<Category, Long> {
}
