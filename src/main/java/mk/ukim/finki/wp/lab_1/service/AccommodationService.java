package mk.ukim.finki.wp.lab_1.service;

import mk.ukim.finki.wp.lab_1.dto.AccommodationDto;
import mk.ukim.finki.wp.lab_1.model.Accommodation;

import java.util.List;
import java.util.Optional;

public interface AccommodationService {

    List<Accommodation> findAll();

    Optional<Accommodation> findById(Long id);

    Accommodation create(AccommodationDto dto);

    Accommodation update(Long id, AccommodationDto dto);

    void delete(Long id);

    Accommodation markAsRented(Long id);
}