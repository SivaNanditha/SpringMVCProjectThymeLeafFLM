package com.flm.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.flm.models.User;



@Controller
public class UserController {
	
	
	@GetMapping("/home")
	public String home(Model model) {
		model.addAttribute("name", "Nanditha");
		model.addAttribute("user", new User());
		return "home";
	}
	
	
//	@GetMapping("/submit")
//	public String submit() {
//		return "Success";
//	}

//	@PostMapping("/submit")
//	public String submit(@RequestParam("name") String name, @RequestParam("password") String password, Model model) {
//	model.addAttribute("name" , name);
//	model.addAttribute("password", password);
//		return "Success";
//	}
	
	@PostMapping("/submit")
	public String submit(@ModelAttribute("user") User user, Model model) {
	model.addAttribute("name" , user.getName());
	model.addAttribute("password", user.getPassword());
		return "Success";
	}
	
	
	@GetMapping("/users")
	public String users(Model model) {
		List<User> users = new ArrayList<>();
		users.add(new User("FLM", "Password"));
		users.add(new User("XYZ", "Secret"));
		users.add(new User("ABC", "Niku matramey cheptha"));
		model.addAttribute("usersList",users );
		return "users";
		
		
	}
}
