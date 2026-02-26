package com.logger.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
// i have added logger here 
	Logger log = LoggerFactory.getLogger(StudentController.class);
	
	@Autowired
	private StudentService service;
	
	@GetMapping("/studentById")
	public ResponseEntity<?> getStudentById(@RequestParam long id){
		//  i have use log here 
		log.info("Inside getStudentById() method");
		StudentDto dto = service.getStudentById(id);
		if(dto==null) {
		//  i have use log here 
			log.error("No record found for id :" + id);
			return new ResponseEntity<>("No record found", HttpStatus.OK);
			
		}
	//  i have use log here 
		log.info("Record found");
		return new ResponseEntity<>(dto, HttpStatus.OK);
	}
}
