package com.railswift.dto;

import java.time.LocalTime;

import com.railswift.validation.TrainNoValid;

import jakarta.validation.constraints.Pattern;

public class TrainDto {
	private long id;

//	@NotEmpty(message = "train no should not be blank !!!!")
//	@Size(min=3,max=20,message = "trainNo should be minimum 3 to 20 character !!!!")
//	@Pattern(regexp = "^\\d+$", message = "Only digits are allowed in train number!")
	@TrainNoValid
	private String trainNo;

	@Pattern(regexp = "^[A-Za-z\\s\\-]+$", message = "Train name can only contain letters, spaces, and hyphens!")
	private String name;
	
	private int totalCoaches;       
	
	private String sourceStationCode;   
	private String sourceStationName;  
	
	private String destinationStationCode;  
	private String destinationStationName;
	
	private LocalTime departureTime;   
	private LocalTime arrivalTime;     
	
	
	
	private boolean isRunning;       

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getTrainNo() {
		return trainNo;
	}

	public void setTrainNo(String trainNo) {
		this.trainNo = trainNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getTotalCoaches() {
		return totalCoaches;
	}

	public void setTotalCoaches(int totalCoaches) {
		this.totalCoaches = totalCoaches;
	}

	public String getSourceStationCode() {
		return sourceStationCode;
	}

	public void setSourceStationCode(String sourceStationCode) {
		this.sourceStationCode = sourceStationCode;
	}

	public String getSourceStationName() {
		return sourceStationName;
	}

	public void setSourceStationName(String sourceStationName) {
		this.sourceStationName = sourceStationName;
	}

	public String getDestinationStationCode() {
		return destinationStationCode;
	}

	public void setDestinationStationCode(String destinationStationCode) {
		this.destinationStationCode = destinationStationCode;
	}

	public String getDestinationStationName() {
		return destinationStationName;
	}

	public void setDestinationStationName(String destinationStationName) {
		this.destinationStationName = destinationStationName;
	}

	public LocalTime getDepartureTime() {
		return departureTime;
	}

	public void setDepartureTime(LocalTime departureTime) {
		this.departureTime = departureTime;
	}

	public LocalTime getArrivalTime() {
		return arrivalTime;
	}

	public void setArrivalTime(LocalTime arrivalTime) {
		this.arrivalTime = arrivalTime;
	}


	public boolean isRunning() {
		return isRunning;
	}

	public void setRunning(boolean isRunning) {
		this.isRunning = isRunning;
	}
	
	
}
