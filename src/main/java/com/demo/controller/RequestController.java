package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.service.RequestProcessorService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
public class RequestController {
	
	@Autowired
	private RequestProcessorService processorService;
	

	@GetMapping("/request1")
	public void processRequest1(HttpServletRequest request, HttpServletResponse  response) {
		System.out.println("Request Recived");
		processorService.processRequest1(response);
	}
	
	
}
