package com.thuchanh.travel.controller;

import com.thuchanh.travel.entity.Place;
import com.thuchanh.travel.repository.PlaceRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/places")
@CrossOrigin("*")
public class PlaceController {
    private final PlaceRepository repo;

    public PlaceController(PlaceRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/getAllPlace")
    public List<Place> getAllPlace() {
        return repo.findAll();
    }
}