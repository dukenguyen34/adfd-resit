package com.thuchanh.travel.repository;

import com.thuchanh.travel.entity.Place;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlaceRepository extends JpaRepository<Place, Long> {}
