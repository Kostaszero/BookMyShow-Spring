package com.driver.BookMyShow_Spring.Controllers;

import com.driver.BookMyShow_Spring.Dtos.RequestDtos.TheatreDto;
import com.driver.BookMyShow_Spring.Dtos.ResponseDtos.TheatreResDto;
import com.driver.BookMyShow_Spring.Models.Theatre;
import com.driver.BookMyShow_Spring.Services.TheatreService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController()
@RequestMapping("/theatre")
public class TheatreController {
    private final TheatreService theatreService;

    public TheatreController(TheatreService theatreService) {
        this.theatreService = theatreService;
    }

    @GetMapping("/{city}")
    public List<Theatre> getTheatresInCity(@PathVariable String city) {
        return theatreService.getTheatresByCity(city);
    }

    @PostMapping("/add")
    public TheatreResDto addTheatre(@RequestBody TheatreDto theatreDto) {
        return theatreService.addTheatre(theatreDto);
    }

    @GetMapping("/shows/{city}/{movieTitle}")
    public List<Map<String, Object>> getShowsByCityAndMovie(@PathVariable String city, @PathVariable String movieTitle) {
        return theatreService.getTheatresWithShows(city, movieTitle);
    }

}
