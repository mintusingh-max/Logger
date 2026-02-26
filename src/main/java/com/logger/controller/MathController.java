package com.logger.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.logger.service.MathService;
@RestController
@RequestMapping("/api")

public class MathController {
	
	// we can put logger in controller as well
	// our api will call logger in that logger info, from there what's happening service layer is called 
	// every where we put the log.
	// so it will keep printing all the information which will help us to understand the flow 
@Autowired
private MathService mathService;

@GetMapping("/add")
	
	public int add(@RequestParam int a,@RequestParam int b ) {
		return mathService.addNumber(a,b);
	}
}

