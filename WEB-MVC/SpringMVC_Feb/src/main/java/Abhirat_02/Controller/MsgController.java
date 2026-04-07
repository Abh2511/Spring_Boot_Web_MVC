package Abhirat_02.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class MsgController {
	
	@GetMapping("/february")
	public ModelAndView getMsg2()
	{
		ModelAndView ob = new ModelAndView();
		ob.addObject("msg2" ,"Good AfterNoon...!!");
		ob.setViewName("index");
		
		return ob;
	}
	
	@GetMapping("/abhirat") 
	public ModelAndView getMsg1()
	{
		ModelAndView ob = new ModelAndView();
		
		ob.addObject("msg","Welcome To The College");
		ob.setViewName("index");
		
		return ob;
	}
	
	@GetMapping("/Tuesday")
	public ModelAndView getMsg3()
	{
		ModelAndView ob = new ModelAndView();
		
		ob.addObject("name" , "Abhirat Bawane From Pulgaon");
		ob.setViewName("index");
		
		
		return ob;
		
	}
}
