package Abhirat_02.Controller;

import Abhirat_02.Binding.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class UserController {
	
	
	@GetMapping("/Tent")
	public ModelAndView loadForm() {
		
		ModelAndView obAndView = new ModelAndView();
		
		obAndView.addObject("userObj",new User());
		
		obAndView.setViewName("sdf");
		
		return obAndView;
			
	}
	
	@PostMapping("/user")
	public ModelAndView handleUserFormSubmit(User user)
	{
		
		System.out.println(user);
		// To Save Data in DB
		
		ModelAndView ob = new ModelAndView();
		ob.addObject("msg","User DetailedSave Successfull");
		ob.setViewName("success");
		
		return ob;
	}
}
