package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoRestController {
	
	@GetMapping("/name")
	public String getName() {
		String name="vikash";
		name=null;
		name.length();
		return "name";
	}
	
	@GetMapping("/user")
	public String getAccount(@RequestParam("id") Integer id) {
		String msg="hello user ";
		if(id>=100) return msg+id;
		else throw new UserNotFoundException("Invalid user id.");
		
	}
}
