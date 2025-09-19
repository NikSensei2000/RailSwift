package com.railswift.serviceImpl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.railswift.Application;
import com.railswift.dto.PageResponse;
import com.railswift.dto.StationDto;
import com.railswift.exception.ResourceNotFoundException;
import com.railswift.mapper.StationMapper;
import com.railswift.model.Station;
import com.railswift.repository.StationRepository;
import com.railswift.service.StationService;

@Service
public class StationServiceImpl implements StationService {

 
	
	private final StationMapper mapper;
	private final StationRepository stationRepository;
	
	public StationServiceImpl(StationMapper mapper,StationRepository stationRepository) {
		this.mapper =mapper;
		this.stationRepository=stationRepository;
 	}
	

	@Override
	public StationDto saveStation(StationDto dto) {
		Station entity = mapper.toEntity(dto);
		Station save = stationRepository.save(entity);
		return mapper.toDto(save);
	}

	@Override
	public StationDto getById(long stationid) {
		Station station = stationRepository.findById(stationid).orElseThrow(()-> new ResourceNotFoundException("station not exists with id" +stationid));
		StationDto dto = mapper.toDto(station);
		return dto;
	}

	@Override
	public List<StationDto> getAllStation() {
		List<Station> stations = stationRepository.findAll();
		List<StationDto> stationlist = stations.stream().map(s->mapper.toDto(s)).toList();
		return stationlist;
	}

	@Override
	public StationDto updateStation(long stationid, StationDto dto) {
		stationRepository.findById(stationid).orElseThrow(()-> new ResourceNotFoundException("station not exists with id" +stationid));
		
		Station entity = mapper.toEntity(dto);
		entity.setId(stationid);
		Station save = stationRepository.save(entity);
		StationDto dto2 = mapper.toDto(save);
		return dto2;
	}


	@Override
	public PageResponse<StationDto> findStationWithPagination(int pageNumber, int pageSize, String sortByField,
			String sortDirection) {
		Sort  sort=Sort.by(sortByField).descending();
		if(sortDirection.equals("asc")) {
			sort=Sort.by(sortByField).ascending();
		}
		PageRequest pagerequest = PageRequest.of(pageNumber, pageSize,sort);
		Page<Station> page = stationRepository.findAll(pagerequest);
		List<Station> station = page.getContent();
		List<StationDto> stationList = station.stream().map(s->mapper.toDto(s)).toList();
		PageResponse<StationDto> response=new PageResponse<>();
		response.setContent(stationList);
		response.setLast(page.isLast());
		response.setPageNumber(pageNumber);
		response.setPageSize(pageSize);
		response.setTotalElement(page.getTotalElements());
		
		return response;
	}

	
	
}
