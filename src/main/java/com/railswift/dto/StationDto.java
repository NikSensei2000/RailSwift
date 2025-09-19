package com.railswift.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class StationDto {

	
	private Long id;
	
	@NotEmpty(message = "station code should not be blank !!!!")
	@Size(min=3,max=20,message = "station code should be minimum 3 to 20 character !!!!")
	@Pattern(regexp = "^\\d+$", message = "Only digits are allowed in station code!")
     private String code;      
	
	@Pattern(regexp = "^[A-Za-z\\s\\-]+$", message = "station name can only contain letters, spaces, and hyphens!")
    private String name;        
	private String city;        
    private String state;
    
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	} 
    
    
    
}
