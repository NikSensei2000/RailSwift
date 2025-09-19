package com.railswift.service;

import java.util.List;


import com.railswift.dto.PageResponse;
import com.railswift.dto.StationDto;

public interface StationService {

	public StationDto saveStation(StationDto dto);
	public StationDto getById(long stationid);
	public List<StationDto> getAllStation();
	public StationDto updateStation(long stationid,StationDto dto);
	public PageResponse<StationDto> findStationWithPagination(int pageNumber,int pageSize,String sortByField,String sortDirection);
	
	
}
