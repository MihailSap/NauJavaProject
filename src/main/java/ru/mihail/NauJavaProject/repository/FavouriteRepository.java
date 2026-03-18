package ru.mihail.NauJavaProject.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.mihail.NauJavaProject.model.Favourite;

@Repository
public interface FavouriteRepository extends CrudRepository<Favourite, Long> {
}
