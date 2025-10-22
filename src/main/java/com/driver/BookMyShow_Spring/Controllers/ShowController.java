package com.driver.BookMyShow_Spring.Controllers;

import com.driver.BookMyShow_Spring.Dtos.RequestDtos.ShowDto;
import com.driver.BookMyShow_Spring.Services.ShowService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/show")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    @PostMapping("/add")
    public String addShow(@RequestBody ShowDto showDto) {
        boolean showAdded = showService.addShow(showDto);
        return "Added Show for: "+showDto.toString();
    }
}
