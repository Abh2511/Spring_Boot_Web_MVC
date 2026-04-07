package Abhirat_02.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import Abhirat_02.bindings.Book;

public class BookController {
	
	// method 1 To Load The Form (GET)
	
	// method 2 : To Handle Form Submission
	
	@GetMapping("/book")
	public ModelAndView loadForm()
	{

		ModelAndView mav = new ModelAndView();
		
		mav.addObject("bookObj ",new Book());
		
		mav.setViewName("bookview");
		
		return mav;
	}
	// method 2 : To Handle Form Submission
	
	
	@PostMapping("/book")
	public ModelAndView handleBookSubmit(Book book)
	{
		System.out.println(book);
		// Todo : Save data into db
		
		ModelAndView ob = new ModelAndView();
		
		ob.addObject("msg","Book Saved Successfully");
		
		ob.setViewName("success");
		
		return ob;
	}
	
}
