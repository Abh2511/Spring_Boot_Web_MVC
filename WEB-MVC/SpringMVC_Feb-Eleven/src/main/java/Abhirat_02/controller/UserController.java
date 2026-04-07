package Abhirat_02.controller;

import org.springframework.objenesis.instantiator.basic.NewInstanceInstantiator;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import Abhirat_02.bindings.User;

@Controller
public class UserController {

	@GetMapping("/user")
	public ModelAndView loadForm()
	{
		ModelAndView mav = new ModelAndView();
		
		mav.addObject("userObj",new User());
		
		mav.setViewName("index");
		
		return mav;
	}
	
	@PostMapping("/user")
	public ModelAndView handleUserFormSubmit(User user)
	{
		System.out.println(user);
		//TODO Save Data in DB
		
		ModelAndView ob = new ModelAndView();
		
		ob.addObject("msg","User Dateails Saved");
		
		ob.setViewName("success");
		
		return ob;
	
	}
	
}
