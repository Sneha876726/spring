package com.mvc;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

public class HomeController {

	//@RequestMapping(value="/",method=RequestMethod.GET)
	@GetMapping("/")//
	
	public String myHomePage() {
		return "index";//logical view
	}
}

