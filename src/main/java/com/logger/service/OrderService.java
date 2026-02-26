package com.logger.service;

// commenting this class bcoz of using UserService class , i not commneted no problem 

// i have list Logger Log4J, Log4j2, Logback, Logstash but i am using Logback 

import lombok.extern.slf4j.Slf4j;  //Perform import from slf4J

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

 
//@Slf4j  // Enables logging without needing explicit LoggerFactory

@Service //Spring IOC will generate it's bean
public class OrderService {
// STEP 2
	// LoggerFactory importing  from slf4j(although internal implementation is log back) 
	// but we are following slf4j bcoz whatever define in sl4j as per that standard i will write code
	// bcoz tommorow if i want to change from Log4j to  Log4j or Logback2 , it will become easier for me 
	 private Logger log = LoggerFactory.getLogger(OrderService.class);// LoggerFactory.getLogger to this giving class name 
	 // LoggerFactory is class 
	 // log is also a class

	 
	      //step1 creating method processOrder in that supplying orderId
	    public void processOrder(int orderId) { 
	        log.info("Processing order with ID: {}", orderId);// it will print log.info telling processOrder with id orderId <= 0
                       // STEP 3
	        // using Logback i got this method info.
	        // what info does- when we call this method 'processOrder' it tells u have enter this method 'info' 
	        // in the console when this line/output run(log.info("Processing order with ID: {}", orderId);)
	        // i know i have entered  this method & processing the  order with this orderId 1 
	        
	        if (orderId <= 0) { // if true don't execute any code further
	          log.error("invalid order ID:{}",orderId);
	            return;
	        }

	        log.debug("Checking inventory for order ID: {}", orderId);
	        
	        try {
	            // Simulating some order processing logic
	            Thread.sleep(2000);
	            log.info("Order {} processed successfully!", orderId);
	            // STEP 4
	            // when the above line run than we can say ordered have been processed & this is your OrderId
	        } catch (InterruptedException e) {
	           //STEP 5
	        	
	        	//I will capture in log error or in log File 
	        	// When exception occur we can write here 
	        	//
	         log.error("Error processing order: {}", orderId, e);
	        } // to call above method go to main class
	    
			
	    }}  

