package Abhirat_02.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.objenesis.instantiator.basic.NewInstanceInstantiator;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import Abhirat_02.Entity.Product;
import Abhirat_02.service.ProductService;



@Controller
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	// load form -GET
	
	@GetMapping("/")
	public ModelAndView loadForm()
	{
		ModelAndView ob = new ModelAndView();
    	ob.addObject("pobj" , new Product()); // for form binding
		ob.setViewName("index");
		
		return ob;
	}
	
    // save Product - Post
	
	@PostMapping("/product")
	public ModelAndView saveProduct (Product pobj)
	{
		ModelAndView obj = new ModelAndView();
		
        boolean status = productService.saveProduct(pobj);
		
        if(status) {
        	obj.addObject("smsg","Product Saved");
        	
        }else {
        	 obj.addObject("emsg" , "Failed To Save");
        }
		
        obj.addObject("pobj",new Product());
        obj.setViewName("index");
        
		return obj;	
	}
	
	// get products - GET
	
	@GetMapping("/products")
	public ModelAndView viewProducts() 
	{
		
		List<Product> productsList = productService.getAllProducts();
		
		ModelAndView mav = new ModelAndView();
		
		mav.addObject("plist" , productsList);
		
		mav.setViewName("data");
		
		return mav;
	}
}
