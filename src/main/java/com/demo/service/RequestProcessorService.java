package com.demo.service;


import java.io.OutputStream;

import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletResponse;

@Service
public class RequestProcessorService {

	public void processRequest1(HttpServletResponse response) {
		


	    try (OutputStream outputStream = response.getOutputStream()) {
	        int i = 0;
	        while (i < 10) {
	            String respString = "Sending Response of loop No - " + i ;
	            respString += "Responding thread Name " + Thread.currentThread().getName() +"\n";
	            byte[] respBytes = respString.getBytes();
	            outputStream.write(respBytes);
	            outputStream.flush(); 
	            System.out.println("Response Written to client: " + i);
	            System.out.println("Responding thread Name " + Thread.currentThread().getName());
	            i++;
	            Thread.sleep(3000);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	
}
