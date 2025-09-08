package management.film.repository;

import management.film.entity.FilmCharacterize;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FilmCharacterizeRepository extends JpaRepository<FilmCharacterize,Integer> {
}
