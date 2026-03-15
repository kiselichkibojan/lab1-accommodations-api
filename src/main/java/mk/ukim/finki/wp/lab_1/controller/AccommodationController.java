package mk.ukim.finki.wp.lab_1.controller;

import jakarta.validation.Valid;
import mk.ukim.finki.wp.lab_1.dto.AccommodationDto;
import mk.ukim.finki.wp.lab_1.model.Accommodation;
import mk.ukim.finki.wp.lab_1.service.AccommodationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accommodations")
public class AccommodationController {

    private final AccommodationService accommodationService;

    public AccommodationController(AccommodationService accommodationService) {
        this.accommodationService = accommodationService;
    }

    @GetMapping
    public List<Accommodation> findAll() {
        return accommodationService.findAll();
    }

    @GetMapping("/{id}")
    public Accommodation findById(@PathVariable Long id) {
        return accommodationService.findById(id).orElseThrow();
    }

    @PostMapping
    public Accommodation create(@Valid @RequestBody AccommodationDto dto) {
        return accommodationService.create(dto);
    }

    @PutMapping("/{id}")
    public Accommodation update(@PathVariable Long id,
                                @Valid @RequestBody AccommodationDto dto) {
        return accommodationService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        accommodationService.delete(id);
    }

    @PostMapping("/{id}/rent")
    public Accommodation rent(@PathVariable Long id) {
        return accommodationService.markAsRented(id);
    }
}