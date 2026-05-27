package com.techmahindra.countriescities.repository;

import com.techmahindra.countriescities.model.City;
import com.techmahindra.countriescities.model.Country;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class DataRepository {

    private final List<Country> countries = List.of(
            new Country(1L, "Spain"),
            new Country(2L, "France"),
            new Country(3L, "Germany"),
            new Country(4L, "Italy"),
            new Country(5L, "Mexico")
    );

    private final List<City> cities = List.of(
            new City(1L, "Madrid", 1L, 3223000, "28001", "Capital of Spain"),
            new City(2L, "Barcelona", 1L, 1620000, "08001", "Capital of Catalonia"),
            new City(3L, "Valencia", 1L, 791413, "46001", "Third largest city in Spain"),
            new City(4L, "Seville", 1L, 688711, "41001", "Capital of Andalusia"),
            new City(5L, "Bilbao", 1L, 345821, "48001", "Largest city in the Basque Country"),
            new City(6L, "Paris", 2L, 2161000, "75001", "Capital of France"),
            new City(7L, "Marseille", 2L, 861635, "13001", "Second largest city in France"),
            new City(8L, "Lyon", 2L, 513275, "69001", "Third largest city in France"),
            new City(9L, "Toulouse", 2L, 471941, "31000", "Fourth largest city in France"),
            new City(10L, "Nice", 2L, 340017, "06000", "Fifth largest city in France"),
            new City(11L, "Berlin", 3L, 3645000, "10115", "Capital of Germany"),
            new City(12L, "Munich", 3L, 1472000, "80331", "Capital of Bavaria"),
            new City(13L, "Hamburg", 3L, 1841000, "20095", "Second largest city in Germany"),
            new City(14L, "Frankfurt", 3L, 753056, "60311", "Financial capital of Germany"),
            new City(15L, "Cologne", 3L, 1085664, "50667", "Fourth largest city in Germany"),
            new City(16L, "Rome", 4L, 2873000, "00100", "Capital of Italy"),
            new City(17L, "Milan", 4L, 1352000, "20121", "Fashion capital of Italy"),
            new City(18L, "Naples", 4L, 967069, "80100", "Third largest city in Italy"),
            new City(19L, "Turin", 4L, 886837, "10121", "Industrial capital of Italy"),
            new City(20L, "Florence", 4L, 382258, "50121", "Capital of Tuscany"),
            new City(21L, "Mexico City", 5L, 9209944, "06000", "Capital of Mexico"),
            new City(22L, "Guadalajara", 5L, 1495189, "44100", "Capital of Jalisco"),
            new City(23L, "Monterrey", 5L, 1142994, "64000", "Capital of Nuevo León"),
            new City(24L, "Puebla", 5L, 1692181, "72000", "Capital of Puebla state"),
            new City(25L, "Cancún", 5L, 888797, "77500", "Major tourist destination in Quintana Roo")
    );

    public List<Country> findAllCountries() {
        return countries;
    }

    public Optional<Country> findCountryById(Long id) {
        return countries.stream().filter(c -> c.id().equals(id)).findFirst();
    }

    public List<City> findCitiesByCountryId(Long countryId) {
        return cities.stream().filter(c -> c.countryId().equals(countryId)).toList();
    }

    public Optional<City> findCityById(Long id) {
        return cities.stream().filter(c -> c.id().equals(id)).findFirst();
    }
}
