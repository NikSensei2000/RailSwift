package com.railswift.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.railswift.dto.TrainDto;
import com.railswift.model.Train;

public interface TrainRepository extends JpaRepository<Train, Long>{

	Optional<Train> findByTrainNo(String trainNo);
}
