package mk.ukim.finki.wp.lab_1.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import mk.ukim.finki.wp.lab_1.model.enums.Category;

public class AccommodationDto {

    @NotBlank
    private String name;

    @NotNull
    private Category category;

    @NotNull
    private Long hostId;

    @Min(1)
    private Integer numRooms;

    public AccommodationDto() {
    }

    public String getName() {
        return name;
    }

    public Category getCategory() {
        return category;
    }

    public Long getHostId() {
        return hostId;
    }

    public Integer getNumRooms() {
        return numRooms;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setHostId(Long hostId) {
        this.hostId = hostId;
    }

    public void setNumRooms(Integer numRooms) {
        this.numRooms = numRooms;
    }
}