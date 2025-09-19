package com.railswift.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="trainimage")
public class TrainImage {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String imagepath;
	private String imagetype;
	private String imagesize;
	private String imageoriginalname;
	
	@OneToOne
	private Train train;
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getImagepath() {
		return imagepath;
	}
	public void setImagepath(String imagepath) {
		this.imagepath = imagepath;
	}
	public String getImagetype() {
		return imagetype;
	}
	public void setImagetype(String imagetype) {
		this.imagetype = imagetype;
	}
	public String getImagesize() {
		return imagesize;
	}
	public void setImagesize(String imagesize) {
		this.imagesize = imagesize;
	}
	public String getImageoriginalname() {
		return imageoriginalname;
	}
	public void setImageoriginalname(String imageoriginalname) {
		this.imageoriginalname = imageoriginalname;
	}
	
	
}
