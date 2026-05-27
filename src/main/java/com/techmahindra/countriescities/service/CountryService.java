package com.techmahindra.countriescities.service;

import com.techmahindra.countriescities.model.City;
import com.techmahindra.countriescities.model.Country;
import com.techmahindra.countriescities.model.PagedResponse;
import com.techmahindra.countriescities.repository.DataRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CountryService {

    private final DataRepository dataRepository;

    public CountryService(DataRepository dataRepository) {
        this.dataRepository = dataRepository;
    }

    public List<Country> getAllCountries() {
        return dataRepository.findAllCountries();
    }

    public Optional<Country> getCountryById(Long id) {
        return dataRepository.findCountryById(id);
    }

    public PagedResponse<City> getCitiesByCountry(Long countryId, int page, int size) {
        List<City> allCities = dataRepository.findCitiesByCountryId(countryId);
        long totalElements = allCities.size();
        int totalPages = (int) Math.ceil((double) totalElements / size);

        int fromIndex = page * size;
        int toIndex = Math.min(fromIndex + size, allCities.size());

        List<City> pageContent;
        if (fromIndex >= allCities.size()) {
            pageContent = List.of();
        } else {
            pageContent = allCities.subList(fromIndex, toIndex);
        }

        return new PagedResponse<>(pageContent, page, size, totalElements, totalPages);
    }

    public Optional<City> getCityById(Long id) {
        return dataRepository.findCityById(id);
    }
}
