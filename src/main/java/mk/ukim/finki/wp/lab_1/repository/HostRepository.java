package mk.ukim.finki.wp.lab_1.repository;

import mk.ukim.finki.wp.lab_1.model.Host;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HostRepository extends JpaRepository<Host, Long> {
}
