package com.logger.service;

import java.util.Optional;

import org.springframework.stereotype.Service;
@Service
public class StudentService {

	
	public StudentDto getStudentById(long id) {
		// IN SERVCIE LAYER WE ARE USING LOGS & logs THAT'S BEEN GENERATED
		log.info("inside Service lyer getStudentById()");
		Optional<Student> opStudent = repo.findById(id);
		if(opStudent.isPresent()) {
			Student student = opStudent.get();
			log.info("found record :"+student.getId()+" "+student.getName());
			return convertToDto(student);
			
		}
		log.error("Record not found - service layer - getStudentsById() ");
		return null;
	}
}
