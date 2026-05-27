package com.techmahindra.countriescities.controller;

import com.techmahindra.countriescities.model.City;
import com.techmahindra.countriescities.model.Country;
import com.techmahindra.countriescities.model.PagedResponse;
import com.techmahindra.countriescities.service.CountryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "Countries & Cities", description = "API for managing countries and their cities")
public class CountryController {

    private final CountryService countryService;

    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @Operation(summary = "Get all countries", description = "Returns available countries")
    @ApiResponse(responseCode = "200")
    @GetMapping("/countries")
    public ResponseEntity<List<Country>> getAllCountries() {
        return ResponseEntity.ok(countryService.getAllCountries());
    }

    @Operation(summary = "Cities by country", description = "Returns cities for Csountry")
    @ApiResponses({
            @ApiResponse(responseCode = "200",
            @ApiResponse(responseCode = "404", description = "Country not found", content = @Content)
    })
    @GetMapping("/countries/{countryId}/cities")
    public ResponseEntity<PagedResponse<City>> getCitiesByCountry(
            @Parameter(description = "Country ID")
            @PathVariable Long countryId,
            @Parameter(description = "Page number")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Number of items per page")
            @RequestParam(defaultValue = "10") int size) {

        if (countryService.getCountryById(countryId).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        PagedResponse<City> response = countryService.getCitiesByCountry(countryId, page, size);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get city details", description = "Returns details")
    @ApiResponses({
            @ApiResponse(responseCode = "200"),
            @ApiResponse(responseCode = "404", description = "City not fond", content = @Content)
    })
    @GetMapping("/cities/{cityId}")
    public ResponseEntity<City> getCityById(
            @Parameter(description = "City ID")
            @PathVariable Long cityId) {

        return countryService.getCityById(cityId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
