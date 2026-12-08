package com.springboot.app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class SBController {

	@GetMapping("/api/getMsg")
	public String getMessage() {
		return "Welcome to Spring boot";
	}
}
