package com.qsp.springBootApp;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
 // mapping
	
	//@RequestParam get data from query string
	@GetMapping("/student")
	public String demo(@RequestParam(name="roll") int id  , @RequestParam(name="name") String studentname ,@RequestParam(name="schoolname") String school)
	{
		return "id is "+ id +" name is " +studentname + " School name is  "+school ;
	}
	
	@PostMapping("/student")
	public String name() {
		return "byeeeeeeeee";
	}
	
	@PutMapping("/student")
	public String m3()
	{
		return "M3 method executing ";
	}
	@DeleteMapping("/student")
	public String m4()
	{
		return "M4 method executing";
	}
	
	@GetMapping("/employee")
	public String m5(@RequestParam(name="id") int empid , @RequestParam(name="name") String empName , @RequestParam(name="salary") double empSalary)
	{
		
		return "employee id is " + empid + "  name is  "+ empName + " salary is "+ empSalary;
	}
}
