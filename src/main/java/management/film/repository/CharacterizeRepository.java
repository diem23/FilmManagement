package management.film.repository;

import management.film.entity.Characterize;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CharacterizeRepository extends JpaRepository<Characterize,Integer> {
}
