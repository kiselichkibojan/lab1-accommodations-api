package mk.ukim.finki.wp.lab_1.repository;

import mk.ukim.finki.wp.lab_1.model.Accommodation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccommodationRepository extends JpaRepository<Accommodation, Long> {
}