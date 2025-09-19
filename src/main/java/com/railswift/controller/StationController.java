package com.railswift.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.railswift.dto.AppConstant;
import com.railswift.dto.PageResponse;
import com.railswift.dto.StationDto;
import com.railswift.service.StationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/station")
public class StationController {


	
	private final StationService stationService;
	
	public StationController(StationService stationService) {
		this.stationService=stationService;
 	}
	
	@PostMapping("/save")
	public ResponseEntity<StationDto> saveStation(@Valid @RequestBody StationDto dto){
		StationDto saveStation = stationService.saveStation(dto);
		return new ResponseEntity<StationDto>(saveStation,HttpStatus.CREATED);
	}
	
	@GetMapping("/getStation/{id}")
	public ResponseEntity<StationDto> findById(@PathVariable long id){
		StationDto stationdto = stationService.getById(id);
		return new ResponseEntity<StationDto>(stationdto,HttpStatus.OK);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<StationDto>> getAllStations(){
		List<StationDto> allStation = stationService.getAllStation();
		return new ResponseEntity<List<StationDto>>(allStation,HttpStatus.OK);
	}
	
	@PutMapping("/update/station/{stationid}")
	public ResponseEntity<StationDto> updateStation(@Valid @RequestBody StationDto dto,@PathVariable long stationid){
	StationDto updateStation = stationService.updateStation(stationid, dto);
	return new ResponseEntity<StationDto>(updateStation,HttpStatus.FOUND);
	}
	
	
	@GetMapping("/page")
	public ResponseEntity<PageResponse<StationDto>>getAllStationWithPagination(
			@RequestParam(value = "pageNumber",defaultValue = AppConstant.pageNumber,required = false)int pageNumber,
			@RequestParam(value = "pageSize",defaultValue = AppConstant.pageSize,required = false)int pageSize,
			@RequestParam(value = "sortBy",defaultValue = AppConstant.sortBy,required = false)String sortBy,
			@RequestParam(value = "sortDirection",defaultValue = AppConstant.sortDirection,required = false)String sortDirection

			){
		
		PageResponse<StationDto> stationWithPagination = stationService.findStationWithPagination(pageNumber, pageSize, sortBy, sortDirection);
		return new ResponseEntity<PageResponse<StationDto>>(stationWithPagination,HttpStatus.OK);
		
	}
	
}
