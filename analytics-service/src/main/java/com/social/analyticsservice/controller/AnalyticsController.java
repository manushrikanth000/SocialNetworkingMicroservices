package com.social.analyticsservice.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {
	
	public ResponseEntity<Map<String,Object>> getDashboard(){
		Map<String,Object> dashboard = new HashMap<>();
		dashboard.put("totalUsers", 1000);
		dashboard.put("totalPosts", 5000);
		dashboard.put("activeSessions", 200);
		return ResponseEntity.ok(dashboard);
	}

}
