package Abhirat_02.runner;

import java.util.Arrays;

import org.apache.tomcat.util.buf.C2BConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import Abhirat_02.Entity.Contact;
import Abhirat_02.repo.ContactRepo;

@Component
public class MyAppRunner implements ApplicationRunner
{
	@Autowired
	private ContactRepo repo;
	
	@Override
	public void run(ApplicationArguments args) throws Exception
	{
		Contact c1 = new Contact();
		c1.setName("John");
		c1.setPhno("2345564213");
		
		Contact c2 = new Contact();
		c2.setName("smith");
		c2.setPhno("345567422");
		
		repo.saveAll(Arrays.asList(c1,c2));
	}

}
