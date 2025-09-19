package com.railswift.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.railswift.dto.TrainDto;
import com.railswift.model.Train;

@Component
public class TrainMapper {

	private final ModelMapper modelMapper;
	public TrainMapper (ModelMapper modelMapper) {
		this.modelMapper=modelMapper;
	}
	
	public Train toEntity(TrainDto dto) {
		return modelMapper.map(dto, Train.class);
	}
	
	public TrainDto toDto(Train entity) {
		return modelMapper.map(entity, TrainDto.class);
	}
	
}
