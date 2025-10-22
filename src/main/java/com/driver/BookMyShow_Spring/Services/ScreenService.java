package com.driver.BookMyShow_Spring.Services;

import com.driver.BookMyShow_Spring.Models.Screen;
import com.driver.BookMyShow_Spring.Repositories.ScreenRepository;
import org.springframework.stereotype.Service;

@Service
public class ScreenService {
    private final ScreenRepository screenRepository;

    public ScreenService(ScreenRepository screenRepository) {
        this.screenRepository = screenRepository;
    }

    public void addSeatsToScreen(){}

    public Screen getScreen(String screenName, Integer theatreId) {
        return screenRepository.findByNameAndTheatre_TheatreID(screenName, theatreId);
    }
}
