package com.railswift.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.railswift.model.Station;

public interface StationRepository extends JpaRepository<Station, Long> {

}
