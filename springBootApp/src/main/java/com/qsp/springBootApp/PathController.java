package com.qsp.springBootApp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PathController {
    // @PathVariable for get path data from url 
	@GetMapping("student/{id}/{name}")
	public String name(@PathVariable(name="id") int id ,@PathVariable(name="name") String name)
	{
		return "id is "+ id + " name is "+ name;
	}
	
}
