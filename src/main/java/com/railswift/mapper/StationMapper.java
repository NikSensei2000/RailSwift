package com.railswift.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.railswift.dto.StationDto;
import com.railswift.model.Station;

@Component
public class StationMapper {

	
	@Autowired
	private Mapper mapper;
	
	public StationDto toDto(Station entity) {
		return mapper.modelMapper().map(entity, StationDto.class);
	}
	
	public Station toEntity(StationDto dto) {
		return mapper.modelMapper().map(dto, Station.class);
	}
}
