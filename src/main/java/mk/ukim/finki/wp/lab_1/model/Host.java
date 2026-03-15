package mk.ukim.finki.wp.lab_1.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Host {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private String name;

    private String surname;

    @ManyToOne
    private Country country;

    public Host() {
    }

}