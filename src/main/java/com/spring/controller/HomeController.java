package com.spring.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.service.RedisCounterService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api")
public class HomeController {

	private final RedisCounterService redisService;

	@Value("${app.instance}")
	private String instanceName;

	public HomeController(
            RedisCounterService redisService) {

        this.redisService = redisService;
    }

	// Endpoint 1
	@GetMapping("/hello")
	public String hello() {

		return "Hello from " + instanceName;
	}

	// Endpoint 2
	@GetMapping("/instance")
	public Map<String, String> getInstance() {

		return Map.of("server", instanceName, "message", "Request handled successfully");
	}

	// Endpoint 3
	@GetMapping("/visits/increment")
	public Map<String, Object> incrementVisits() {

		Long count = redisService.incrementVisits();

		return Map.of("server", instanceName, "totalVisits", count);
	}

	// Endpoint 4
	@GetMapping("/visits")
	public Map<String, Object> getVisits() {

		String count = redisService.getVisits();

		return Map.of("server", instanceName, "totalVisits", count == null ? "0" : count);
	}

	// Endpoint 5
	@GetMapping("/health")
	public Map<String, String> health() {

		return Map.of("status", "UP", "server", instanceName);
	}
}
