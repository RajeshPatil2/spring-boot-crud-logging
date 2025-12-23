package com.micro.examservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExamController {

	@GetMapping("/exam/info")
	public String getExamInfo() {
		return "Welcome to Exam Service - Microservice is running!";
	}
}
