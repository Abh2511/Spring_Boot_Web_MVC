package Abhirat_02.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import Abhirat_02.Binding.Product;

public class ProductController 
{
	
	@GetMapping("/product")
	public ModelAndView loadForm()
	{
		ModelAndView obAndView = new ModelAndView();
		
		obAndView.addObject("productobj" , new Product());
		
		obAndView.setViewName("index");
		
		 return obAndView;
	}

}
