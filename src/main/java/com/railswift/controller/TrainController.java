package com.railswift.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.railswift.dto.AppConstant;
import com.railswift.dto.PageResponse;
import com.railswift.dto.TrainDto;
import com.railswift.exception.NotDevideByZero;
import com.railswift.service.TrainService;

import jakarta.validation.Valid;

@Controller    // for page only
@RestController
@RequestMapping("/api/v1/train")
public class TrainController {

	private final TrainService trainService;
	
	public TrainController(TrainService trainService) {
		this.trainService=trainService;
	}
	
//	@RequestMapping(value = "/save",method = RequestMethod.GET)  // @postmapping("/save") is the combination of this all
	
//	post can only checked with postman because defauld behavour of browser is get only
	@PostMapping("/save")
	public ResponseEntity<TrainDto> saveTrain(@Valid @RequestBody TrainDto dto){
		TrainDto saveTrain = trainService.saveTrain(dto);
		return new ResponseEntity<TrainDto>(saveTrain,HttpStatus.OK);
	}
	
	
	@GetMapping("/getTrain/{trainid}")
	public ResponseEntity<Optional<TrainDto>> getTrainByTrainId(@PathVariable long trainid){
		Optional<TrainDto> single = trainService.getTrainById(trainid);
		return new ResponseEntity<Optional<TrainDto>>(single,HttpStatus.OK);
	}
	
	@GetMapping("/getAllTrain")
	public ResponseEntity<List<TrainDto>> getAllTrains(){
		List<TrainDto> allTrain = trainService.getAllTrain();
		return new ResponseEntity<List<TrainDto>>(allTrain,HttpStatus.FOUND);
	}
	
	@GetMapping("/searchTrain/trainNumber/{trainnumber}")
	public ResponseEntity<Optional<TrainDto>> searchTrainByTrainNumber(@PathVariable String trainnumber){
		Optional<TrainDto> train = trainService.findByTrainNumber(trainnumber);
		return new ResponseEntity<Optional<TrainDto>>(train,HttpStatus.OK);
	}
	
	@PutMapping("/updateTrain/trainid/{trainid}")
	public ResponseEntity<TrainDto> updateTrain(@Valid @PathVariable long trainid,@RequestBody TrainDto dto){
		TrainDto updateTrain = trainService.updateTrain(trainid, dto);
		return new ResponseEntity<TrainDto>(updateTrain,HttpStatus.OK);
	}
	
	
	@GetMapping("/page")
	public ResponseEntity<?> getAllTrainByPaginatin(
			@RequestParam(value = "pageNumber",defaultValue =AppConstant.pageNumber,required = false)int pageNumber,
			@RequestParam(value="pageSize",defaultValue = AppConstant.pageSize,required = false)int pageSize,
			@RequestParam(value="sortBy",defaultValue = AppConstant.pageSize,required = false)String sortBy,
			@RequestParam(value="sortDirection",defaultValue = AppConstant.sortDirection,required = false)String sortDirection
			){
		
		PageResponse<TrainDto> trainPagination = trainService.getAllTrainByPagination(pageNumber, pageSize, sortBy, sortDirection);
						
		return new ResponseEntity<>(trainPagination,HttpStatus.OK);
	}
	
	
	
	
}
