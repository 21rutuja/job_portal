package com.jobPortal.contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobPortal.DTO.AnalyticsResponse;
import com.jobPortal.service.AnalyticsService;

@RestController
@RequestMapping("/api/analystics")
public class AnalyticsController {
	
	@Autowired
	private AnalyticsService analyticsService;
	
	@GetMapping("/summery")
	public ResponseEntity<AnalyticsResponse> getSummey(){
	return ResponseEntity.ok(analyticsService.collectData());
	}

}
