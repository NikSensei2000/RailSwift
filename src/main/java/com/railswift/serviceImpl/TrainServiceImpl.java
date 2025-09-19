package com.railswift.serviceImpl;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MultipartFile;

import com.railswift.Application;
import com.railswift.dto.ErrorResponse;
import com.railswift.dto.PageResponse;
import com.railswift.dto.TrainDto;
import com.railswift.exception.ResourceNotFoundException;
import com.railswift.mapper.TrainMapper;
import com.railswift.model.Station;
import com.railswift.model.Train;
import com.railswift.model.TrainImage;
import com.railswift.repository.StationRepository;
import com.railswift.repository.TrainImageRepository;
import com.railswift.repository.TrainRepository;
import com.railswift.service.FileService;
import com.railswift.service.TrainService;


@Service
public class TrainServiceImpl implements TrainService {

    private final StationServiceImpl stationServiceImpl;

    private final Application application;

    private final StationRepository stationRepository;

	private static final TrainDto trainDto = null;
	private TrainRepository trainRepository;
	private TrainMapper mapper;
	private TrainImageRepository trainImageRepository;
	private FileService fileService;
	public TrainServiceImpl(TrainRepository trainRepository,TrainMapper mapper, StationRepository stationRepository, Application application, 
			StationServiceImpl stationServiceImpl,TrainImageRepository trainImageRepository,FileService fileService) {
		this.trainRepository = trainRepository;
		this.mapper=mapper;
		this.stationRepository = stationRepository;
		this.application = application;
		this.stationServiceImpl = stationServiceImpl;
		this.trainImageRepository=trainImageRepository;
		this.fileService=fileService;
	}
	
	@Override
	public TrainDto saveTrain(TrainDto dto) {
		
		Train entity = mapper.toEntity(dto);
		Train save = trainRepository.save(entity);
		TrainDto traindto = mapper.toDto(save);
		return traindto;
	}

	@Override
	public List<TrainDto> getAllTrain() {
		
		List<Train> trains = trainRepository.findAll();
		List<TrainDto> trainlist = trains.stream().map(t->mapper.toDto(t)).toList();
		return trainlist;
		
	}

	@Override
	public Optional<TrainDto> getTrainById(long id) {
		trainRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("train not found with id "+id));
		Optional<Train> train = trainRepository.findById(id);
		Optional<TrainDto> traindto = train.map(t->mapper.toDto(t));
		return traindto;
	}


	@Override
	public TrainDto updateTrain(long id, TrainDto dto) {
		trainRepository.findById(id).orElseThrow(()-> new RuntimeException("train not found with id "+id));
		Train entity = mapper.toEntity(dto);
		entity.setId(id);
		Train trainUpdate = trainRepository.save(entity);
		TrainDto trainDto = mapper.toDto(trainUpdate);
		return trainDto;
	}

	@Override
	public String deleteTrain(long id) {
		trainRepository.findById(id).orElseThrow(()-> new RuntimeException("train not found with id "+id));
		trainRepository.deleteById(id);
		return "train deleted succesfully with id "+id;
	}

	@Override
	public Optional<TrainDto> findByTrainNumber(String trainNo) {
		trainRepository.findByTrainNo(trainNo).orElseThrow(()-> new RuntimeException("No Such Train Avalilable with Train Number "+trainNo));
		Optional<Train> train = trainRepository.findByTrainNo(trainNo);
		Optional<TrainDto> traindto = train.map(t->mapper.toDto(t));
		return traindto;
	}

	@Override
	public PageResponse<TrainDto> getAllTrainByPagination(int pageNumber, int pageSize, String sortBy,String sortDirection) {
		Sort sort=Sort.by(sortBy).descending();
		if(sortDirection.equals("asc")) {
			sort=Sort.by(sortBy).descending();
		}
		PageRequest pg = PageRequest.of(pageNumber, pageSize);
		Page<Train> page = trainRepository.findAll(pg);
		List<Train> alltrains = page.getContent();
		List<TrainDto> content = alltrains.stream().map(t->mapper.toDto(t)).toList();
		
		PageResponse<TrainDto> response=new PageResponse<>();
		response.setContent(content);
		response.setLast(page.isLast());
		response.setPageNumber(pageNumber);
		response.setPageSize(pageSize);
		response.setTotalElement(page.getTotalElements());
		
		return response;
	}

	@Override
	public TrainImage uploadImageOfTrain(MultipartFile file,String outputpath,String originalFilename, Long trainId) throws IOException {
		Train train = trainRepository.findById(trainId).orElseThrow(()-> new ResourceNotFoundException("OOPS TRAIN ID "+trainId+" IS NOT PRESENT !!!!!!"));
		String imagepath = fileService.saveFile(file, outputpath, originalFilename);
		TrainImage image=new TrainImage();
		
//		image.set
		return null;
	}

	
	
	
}
