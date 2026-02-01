package com.qsp.springBootApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HeaderContoller {

	// to get Header hidden value use RequestHeader annotation	
	@GetMapping("/demo")
	public  String m1(@RequestHeader String name ,@RequestHeader String password , @RequestHeader String Connection ,@RequestHeader(name="User-Agent") String userAgent) {
		return "name :"+ name + " password :"+password + " connction "+ Connection +" useragent : "+userAgent;
		// TODO Auto-generated method stub
	}	
	// to get cookie value use CookieValue annotation	
	@GetMapping("/test")
	public String m2( @CookieValue String name ,@CookieValue(name="pwd") String password ) {
		return "name :" + name + " password :"+ password;
	}
	
	@PostMapping("save")
	public String m3(@RequestBody Student student) {
		return "id :"+ student.getId() + " name : "+ student.getName() +" age : "+ student.getAge() ;
	}
	
	
	
}
