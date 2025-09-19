package com.railswift.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.hibernate.query.Page;
import org.springframework.web.multipart.MultipartFile;

import com.railswift.dto.PageResponse;
import com.railswift.dto.TrainDto;
import com.railswift.model.TrainImage;

public interface TrainService {

	public TrainDto saveTrain(TrainDto dto);
	public List<TrainDto> getAllTrain();
	public Optional<TrainDto> getTrainById(long id);
	Optional<TrainDto> findByTrainNumber(String trainNo);
	public TrainDto updateTrain(long id,TrainDto dto);
	public String deleteTrain(long id);
	
	
	public PageResponse<TrainDto> getAllTrainByPagination(int pageNumber, int pageSize, String sortBy,String sortDirection);
	
	public TrainImage uploadImageOfTrain(MultipartFile file,String outputpath,String originalFilename, Long trainId) throws IOException;
}
