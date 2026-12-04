package springmvc.controller;

import java.util.*;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import springmvc.service.*;

import springmvc.entities.*;

@Controller
public class HomeController {
	@Autowired
	private UserService userService;
	@RequestMapping("/index")
	public ModelAndView index()
	{
		ModelAndView modelAndView=new ModelAndView();
		modelAndView.addObject("heading","Student Details");
		modelAndView.addObject("RollNumber","101");
		modelAndView.addObject("name","Mohammad Mushef");
		modelAndView.setViewName("index");
		return modelAndView;
	}
	@RequestMapping("/help")
	public String help(Model model)
	{
		model.addAttribute("name","Mohammad Mushef");
		model.addAttribute("rollNumber","105");
		List<String>friends=new ArrayList<>();
		friends.add("Nazeer Aheamd");
		friends.add("Balu Ram");
		friends.add("Ballu Bhai");
		
		model.addAttribute("f",friends);
		return "help";
	}
	@RequestMapping("/contect")
	public String Contect()
	{
		return "contect";
	}
	@RequestMapping("/processForm")
public String processForm(@ModelAttribute User user,Model model)
{
	System.out.println("Form Details");
	System.out.println("Email: "+user.getEmail());
	System.out.println("username: "+user.getUsername());
	System.out.println("password: "+user.getPassword());
	int result=userService.add(user);
	System.out.println("User Added with Id: "+result);
		System.out.println("Process Form");
		model.addAttribute("user",user);
	return "success";
}
}
