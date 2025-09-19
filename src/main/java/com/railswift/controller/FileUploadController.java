package com.railswift.controller;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.railswift.service.FileService;

@RestController
@RequestMapping("api/v1/file")
public class FileUploadController {

private FileService fileService;

public FileUploadController(FileService fileService) {
	this.fileService=fileService;
}
	
	@PostMapping("/save")
	public ResponseEntity<?> saveFileToPath(@RequestParam MultipartFile file) throws IOException{
		String saveFile = fileService.saveFile(file, "output/", file.getOriginalFilename());
		String msg=saveFile+" "+"is save here";
		return new ResponseEntity<>(msg,HttpStatus.OK);
	}
	
	
}
