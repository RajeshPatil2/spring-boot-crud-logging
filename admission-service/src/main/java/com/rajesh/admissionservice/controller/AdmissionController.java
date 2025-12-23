package com.rajesh.admissionservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admissions")
public class AdmissionController {

	@GetMapping("/")
	public String getAll() {
		return "All admissions data";
	}
}
