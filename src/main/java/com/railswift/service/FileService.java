package com.railswift.service;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

public interface FileService {

	public String saveFile(MultipartFile file ,String wheretosave,String ogfilename) throws IOException ;
	
}
