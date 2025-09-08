package management.film.repository;

import management.film.entity.AgeRestriction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgeRestrictionRepository extends JpaRepository<AgeRestriction,Integer> {
}
