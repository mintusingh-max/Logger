package com.logger.service;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class MathService {
	
	// keep using logger so that when the application keep growing bigger & bigger, 
	// bcoz than logger will help me to understand application flow, 
	// when some one else has developed the application left the organization looking at the log messages 
	// that will really help me understand that OK  when i am calling this api this controller method is called 
	// from here what happening like this will help me understand

	// create logger instance
    private static final Logger logger = LoggerFactory.getLogger(MathService.class);

    public int addNumber(int a, int b) {// to this method we will supply a&b
        try {
    	logger.info("Attempting to add {} and {}", a, b); // {} will dynamically replace with a&b
         // validate input
    	if(a==Integer.MAX_VALUE || b ==Integer.MAX_VALUE) { //  (|| )or
    		throw new IllegalArgumentException("cannot add numbers that exceed Integer.MAX_VALUE.");
    	}
       int result = a+ b;
       
       // log Success 
       logger.info("Addition successful:{} + {} = {}", a,b, result);
       
       return result;
        } catch (Exception e) {
        	
        	//Log exception
            logger.error("Exception occurred while adding numbers:{}",e.getMessage(), e);
            throw e; // Re-throw the exception to let it propagate
        }
    }
}