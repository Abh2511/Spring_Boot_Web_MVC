package Abhirat_02.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.objenesis.instantiator.basic.NewInstanceInstantiator;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import Abhirat_02.Entity.User;
import Abhirat_02.service.UserService;
import org.springframework.ui.Model;

@Controller
public class UserController {
	
	
	@Autowired
	private UserService userService;
	
	
	// Login - Page Display
	
	@GetMapping("/login")
	public String login(Model model)
	{
		model.addAttribute("user" ,new User());
		return "index";
		
	}
	
	// Login - Button - Handle
	@PostMapping("/login")
	public String handleLogin(User user , Model model)
	{
	     User userObj =	userService.getUser(user.getEmail(),user.getPwd());
	     
	     if(userObj == null)
	     {
	    	 model.addAttribute("emsg" ,"Invalid Credentials ");
	    	 return "index";
	     }
	     else {
	    	 
	    	 model.addAttribute("msg" , userObj.getName()+ ", Welcome to Ashok IT ..");
	    	 return "dashboard";
		}
	}
	
	// Register - Page - Display
	
	@GetMapping("/register")
	public String register(Model model)
	{
		model.addAttribute("user", new User());
		return "registerView";
	}
	
	// register - button - handle
	
	
	@PostMapping("/register")
	public String handleRegister(User user, Model model)
	{
		boolean status = userService.saveUser(user);
		if(status)
		{
			model.addAttribute("smsg","User Registerd");
		}
		else {
			model.addAttribute("emsg","Registeration Failed");
		}
		return "registerView";
	}
	
	// LogOut - Method
	
	@GetMapping("/logout")
	public String logout(Model model)
	{
		model.addAttribute("user", new User());
		return "index";
	}
	
	
	
	

}
