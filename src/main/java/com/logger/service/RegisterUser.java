package com.logger.service;

// after Order service using this class to understand this example


//Log Levels & Their Purpose
// 
//
//Each log level serves a different purpose:
//
//Log Level	Purpose
//TRACE		Most detailed logs, used for debugging deep-level issues. Rarely enabled in production.
//DEBUG		Debugging information useful for developers to track program flow.
//INFO		General application information (e.g., "Application Started Successfully"). Default in Spring Boot.
//WARN		Indications of potential issues (e.g., "Disk Space Low").
//ERROR		Severe issues that may cause the application to fail. 














import lombok.extern.slf4j.Slf4j;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
//@Slf4j
public class RegisterUser {

	
	private Logger log = LoggerFactory.getLogger(RegisterUser.class);
    public void registerUser(String username) { // in this method registerUser we are supplying username 
    	
    	// the moment we entered username is start trace ,  
    	// instead to trace we have multiple log level(TRACE,DEBUG,INFO,WARN,ERROR) all these log i have used here
        log.trace("Entering registerUser method with username: {}", username);// using username which means curly braces {} will dynamically with username
        
       
        if (username == null || username.isEmpty()) {
            log.warn("Username is empty or null!");
            return;
        }

        log.debug("Checking if username {} is already taken...", username);// using username which means curly braces {} will dynamically with username

        if ("admin".equalsIgnoreCase(username)) {
            log.error("Registration failed: Username '{}' is reserved!", username); // using username which means curly braces {} will dynamicall with username
            return;
        }

        log.info("User '{}' registered successfully!", username);
        log.trace("Exiting registerUser method...");
    }

    public void getUserDetails(String username) {
        log.trace("Entering getUserDetails method for username: {}", username);

        if ("testUser".equalsIgnoreCase(username)) {
            log.debug("Fetching details for test user.");
            log.info("User details found for '{}'", username);
        } else {
            log.warn("User '{}' not found in the system!", username);
        }

        log.trace("Exiting getUserDetails method...");
    }
}


// i want to call this method registerUser so go to main class