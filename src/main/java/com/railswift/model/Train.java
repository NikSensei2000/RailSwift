package com.railswift.model;

import java.time.LocalTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name="train")
public class Train {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(unique = true)
	private String trainNo;
	
	private String name;
    private int totalCoaches;      // e.g., total number of coaches
	
    private String sourceStationCode;   // e.g., "NDLS" (New Delhi)
    private String sourceStationName;   // e.g., "New Delhi"

    private String destinationStationCode; // e.g., "HWH" (Howrah)
    private String destinationStationName;

    private LocalTime departureTime;  // e.g., 17:30
    private LocalTime arrivalTime;    // e.g., 10:15

    private boolean isRunning;       // Train active/inactive
	
	
	
	
	
	
	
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

	
	
	
}
