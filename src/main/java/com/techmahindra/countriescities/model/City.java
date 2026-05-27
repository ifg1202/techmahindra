package com.techmahindra.countriescities.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Represents a city")
public record City(
        @Schema(description = "Unique identifier of the city", example = "1")
        Long id,

        @Schema(description = "Name of the city", example = "Madrid")
        String name,

        @Schema(description = "ID of the country this city belongs to", example = "1")
        Long countryId,

        @Schema(description = "Population of the city", example = "3223000")
        Integer population,

        @Schema(description = "Zip code of the city", example = "28001")
        String zipCode,

        @Schema(description = "Short description of the city", example = "Capital of Spain")
        String description
) {}
