package com.aws;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	
	@GetMapping("/hello")
	public String wish() {
		return "Hey kothi...I Hate You ❣️";
		
	}

}
