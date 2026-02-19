package org.example.gp_solutions_hotels.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.gp_solutions_hotels.dto.HotelCreateDto;
import org.example.gp_solutions_hotels.dto.HotelDetailDto;
import org.example.gp_solutions_hotels.dto.HotelShortDto;
import org.example.gp_solutions_hotels.service.HotelService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/property-view")
@Tag(name = "Hotel API", description = "Operations related to hotel management and search")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService hotelService;

    @Operation(summary = "Get all hotels", description = "Retrieve a list of all hotels with short information")
    @GetMapping("/hotels")
    public List<HotelShortDto> getAllHotels() {
        return hotelService.getAllHotels();
    }

    @Operation(summary = "Get hotel details", description = "Retrieve detailed information about a specific hotel by its ID")
    @GetMapping("/hotels/{id}")
    public HotelDetailDto getHotelById(
            @Parameter(description = "Unique identifier of the hotel")
            @PathVariable Long id) {
        return hotelService.getHotelById(id);
    }

    @Operation(summary = "Search hotels", description = "Search for hotels based on various criteria. Returns short information.")
    @GetMapping("/search")
    public List<HotelShortDto> searchHotels(
            @Parameter(description = "Hotel name (partial match)")
            @RequestParam(required = false) String name,

            @Parameter(description = "Hotel brand")
            @RequestParam(required = false) String brand,

            @Parameter(description = "City")
            @RequestParam(required = false) String city,

            @Parameter(description = "Country")
            @RequestParam(required = false) String country,

            @Parameter(description = "List of desired amenities")
            @RequestParam(required = false) List<String> amenities) {
        return hotelService.search(name, brand, city, country, amenities);
    }

    @Operation(summary = "Create a new hotel", description = "Adds a new hotel to the system")
    @PostMapping("/hotels")
    @ResponseStatus(HttpStatus.CREATED)
    public HotelShortDto createHotel(@Valid @RequestBody HotelCreateDto dto) {
        return hotelService.createHotel(dto);
    }

    @Operation(summary = "Add amenities", description = "Adds a list of amenities to an existing hotel")
    @PostMapping("/hotels/{id}/amenities")
    public void addAmenities(
            @Parameter(description = "Unique identifier of the hotel")
            @PathVariable Long id,

            @Parameter(description = "List of amenities to add", example = "[\"WiFi\", \"Parking\"]")
            @RequestBody List<String> amenities) {
        hotelService.addAmenities(id, amenities);
    }

    @Operation(
            summary = "Get histogram",
            description = "Returns the number of hotels grouped by a specific parameter (brand, city, country, amenities)"
    )
    @GetMapping("/histogram/{param}")
    public Map<String, Long> getHistogram(
            @Parameter(description = "Grouping parameter", example = "city")
            @PathVariable String param) {
        return hotelService.getHistogram(param);
    }
}