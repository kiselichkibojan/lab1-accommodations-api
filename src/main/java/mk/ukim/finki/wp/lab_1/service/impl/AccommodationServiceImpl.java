package mk.ukim.finki.wp.lab_1.service.impl;

import mk.ukim.finki.wp.lab_1.dto.AccommodationDto;
import mk.ukim.finki.wp.lab_1.model.Accommodation;
import mk.ukim.finki.wp.lab_1.model.Host;
import mk.ukim.finki.wp.lab_1.repository.AccommodationRepository;
import mk.ukim.finki.wp.lab_1.repository.HostRepository;
import mk.ukim.finki.wp.lab_1.service.AccommodationService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AccommodationServiceImpl implements AccommodationService {

    private final AccommodationRepository accommodationRepository;
    private final HostRepository hostRepository;

    public AccommodationServiceImpl(AccommodationRepository accommodationRepository,
                                    HostRepository hostRepository) {
        this.accommodationRepository = accommodationRepository;
        this.hostRepository = hostRepository;
    }

    @Override
    public List<Accommodation> findAll() {
        return accommodationRepository.findAll();
    }

    @Override
    public Optional<Accommodation> findById(Long id) {
        return accommodationRepository.findById(id);
    }

    @Override
    public Accommodation create(AccommodationDto dto) {

        Host host = hostRepository.findById(dto.getHostId()).orElseThrow();

        Accommodation accommodation = new Accommodation();

        accommodation.setName(dto.getName());
        accommodation.setCategory(dto.getCategory());
        accommodation.setHost(host);
        accommodation.setNumRooms(dto.getNumRooms());
        accommodation.setCreatedAt(LocalDateTime.now());

        return accommodationRepository.save(accommodation);
    }

    @Override
    public Accommodation update(Long id, AccommodationDto dto) {

        Accommodation accommodation = accommodationRepository.findById(id).orElseThrow();
        Host host = hostRepository.findById(dto.getHostId()).orElseThrow();

        accommodation.setName(dto.getName());
        accommodation.setCategory(dto.getCategory());
        accommodation.setHost(host);
        accommodation.setNumRooms(dto.getNumRooms());
        accommodation.setUpdatedAt(LocalDateTime.now());

        return accommodationRepository.save(accommodation);
    }

    @Override
    public void delete(Long id) {
        accommodationRepository.deleteById(id);
    }

    @Override
    public Accommodation markAsRented(Long id) {

        Accommodation accommodation = accommodationRepository.findById(id).orElseThrow();

        accommodation.setNumRooms(accommodation.getNumRooms() - 1);

        return accommodationRepository.save(accommodation);
    }
}