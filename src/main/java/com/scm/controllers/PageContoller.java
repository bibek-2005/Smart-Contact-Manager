package com.scm.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PageContoller {
	@RequestMapping("/home")
	public String home(Model model) {
		System.out.println("home page");
		model.addAttribute("webname","About Smart Contact Manager");
		model.addAttribute("university","GIETU");
		model.addAttribute("githubrepo","https://github.com/bibek-2005");
		return "home";
	}
	//about
	@RequestMapping("/about")
	public String aboutPage() {
		System.out.println("this is my about page :");
		return "about";
	}
	// service 
	
	@RequestMapping("/services")
	public String servicesPage() {
		System.out.println("Services loading ");
		return "services";
	}
	
	 
}
