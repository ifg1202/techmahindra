package com.techmahindra.countriescities.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Represents a country")
public record Country(
        @Schema(description = "Unique identifier of the country", example = "1")
        Long id,

        @Schema(description = "Name of the country", example = "Spain")
        String name
) {}
