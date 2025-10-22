package com.driver.BookMyShow_Spring.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Theatre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "theatre_id")
    private Integer theatreID;

    private String name;

    @Column(unique = true)
    private String address;
    private int totalScreens;

    public Integer getTheatreID() {
        return theatreID;
    }

    public void setTheatreID(Integer theatreID) {
        this.theatreID = theatreID;
    }

//    @OneToMany(mappedBy = "theatre", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    @JsonManagedReference
//    private List<Screen> screenList;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "city_id", nullable = false)
    @JsonBackReference
    private City city;

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getTotalScreens() {
        return totalScreens;
    }

    public void setTotalScreens(int totalScreens) {
        this.totalScreens = totalScreens;
    }

//    public List<Screen> getScreenList() {
//        return screenList;
//    }
//
//    public void setScreenList(List<Screen> screenList) {
//        this.screenList = screenList;
//    }

}
