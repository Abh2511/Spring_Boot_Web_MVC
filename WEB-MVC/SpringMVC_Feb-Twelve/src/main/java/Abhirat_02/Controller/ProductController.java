package Abhirat_02.Controller;

//import org.springframework.objenesis.instantiator.basic.NewInstanceInstantiator;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import Abhirat_02.Entity.Product;

@Controller

public class ProductController {

	@GetMapping("/a")
	public ModelAndView viewHompage()
	{
		ModelAndView obj = new ModelAndView();
		
		obj.addObject("productObj" ,new Product());
		
		obj.setViewName("index");
		
		return obj;
		
	}
}
