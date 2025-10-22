package com.driver.BookMyShow_Spring.Services;

import com.driver.BookMyShow_Spring.Dtos.RequestDtos.TheatreDto;
import com.driver.BookMyShow_Spring.Dtos.ResponseDtos.ShowResDto;
import com.driver.BookMyShow_Spring.Dtos.ResponseDtos.TheatreResDto;
import com.driver.BookMyShow_Spring.Dtos.ResponseDtos.TheatreShowListingDto;
import com.driver.BookMyShow_Spring.Models.City;
import com.driver.BookMyShow_Spring.Models.Theatre;
import com.driver.BookMyShow_Spring.Repositories.CityRepository;
import com.driver.BookMyShow_Spring.Repositories.ShowRepository;
import com.driver.BookMyShow_Spring.Repositories.TheatreRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class TheatreService {
    private final TheatreRepository theatreRepository;
    private final CityRepository cityRepository;
    private final ShowRepository showRepository;

    public TheatreService(TheatreRepository theatreRepository, CityRepository cityRepository, ShowRepository showRepository) {
        this.theatreRepository = theatreRepository;
        this.cityRepository = cityRepository;
        this.showRepository = showRepository;
    }

    public TheatreResDto addTheatre(TheatreDto theatreDto) {
        Theatre theatre = theatreDtoToTheatre(theatreDto);
        theatreRepository.save(theatre);
        return theatreResDtoToTheatre(theatre);
    }

    public List<Theatre> getTheatresByCity(String city){
        return theatreRepository.findByCity_name(city);
    }

    private Theatre theatreDtoToTheatre(TheatreDto theatreDto) {
        Theatre theatre = new Theatre();
        theatre.setName(theatreDto.name());
        theatre.setAddress(theatreDto.address());
        theatre.setTotalScreens(theatreDto.totalScreens());

        Optional<City> cityOpt = cityRepository.findByName(theatreDto.city());
        if (cityOpt.isPresent())
            theatre.setCity(cityOpt.get());
        else
            throw new IllegalArgumentException("City not found: "+theatreDto.city());

        return theatre;
    }

    private TheatreResDto theatreResDtoToTheatre(Theatre theatre) {
        return new TheatreResDto(
                    theatre.getName(),
                    theatre.getAddress()
                );
    }

    public List<Map<String, Object>> getTheatresWithShows(String cityName, String movieTitle) {
        List<TheatreShowListingDto> flatList = showRepository.findShowsByCityAndMovie(cityName, movieTitle);
        Map<String, List<TheatreShowListingDto>> groupedByTheatre = flatList.stream()
                .collect(Collectors.groupingBy(TheatreShowListingDto::theatreName));

        List<Map<String, Object>> result = new ArrayList<>();

        groupedByTheatre.forEach((theatreName, shows) -> {
            TheatreShowListingDto theatreDetails = shows.getFirst();
            List<ShowResDto> showRes = shows.stream()
                    .map(dto -> new ShowResDto(
                            dto.showId(), dto.screenName(), dto.showTime()
                    ))
                    .toList();
            Map<String, Object> theatreEntry = new LinkedHashMap<>();
            theatreEntry.put("theatreName", theatreName);
            theatreEntry.put("address", theatreDetails.theatreAddress());
            theatreEntry.put("shows", showRes);

            result.add(theatreEntry);
        });

        return result;
    }
}
