package Abhirat_02.Controller;

import org.springframework.objenesis.instantiator.basic.NewInstanceInstantiator;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import Abhirat_02.Binding.Book;

public class BookController {
	// Method 1 : To Load form (GET)
	
	@GetMapping("/book")
	public ModelAndView loadForm()
	{
		ModelAndView ob = new ModelAndView();
		
	    ob.addObject("bookObj" , new Book()); 
	    ob.setViewName("bookView");
	    
		return ob;
	}
	
	// method 2 : To Handle form Submission (*post)
	@PostMapping("/book")
	public ModelAndView handleBookSubmit(Book book)
	{
		System.out.println(book);
		//Todo :Save datainto db
		
		ModelAndView mav = new ModelAndView();
		mav.addObject("msg","Book Saved Successfully");
		mav.setViewName("success");
		return mav;
	}
}
