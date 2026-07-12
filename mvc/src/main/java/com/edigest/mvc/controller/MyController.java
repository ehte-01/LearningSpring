package com.edigest.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MyController {
	@RequestMapping("/hello")
	public String helloWorld() {
		return "helloWorld";
	}
	
	@RequestMapping("/bye")
	public String byeWorld() {
		return "bye";
	}
	
//	@RequestMapping("/myEndPoint")
//	public String returnParam(@RequestParam String myParameter,Model model) {
//		model.addAttribute("myModelAttribute",myParameter);
//		return "myView";
//	}
	
//	@RequestMapping("/myBook")
//	public String returnParam(@RequestParam String bookName,Model model) {
//		model.addAttribute("myBookName",bookName);
//		return "myView";
//	}
	
	@RequestMapping("/myBook")
	public String returnParam(@RequestParam("bookName") String theBookName,@RequestParam("price") int myPrice,Model model) {
		model.addAttribute("myBookName",theBookName);
		model.addAttribute("myBeautifulPrice",myPrice);
		return "myView";
	}
}
