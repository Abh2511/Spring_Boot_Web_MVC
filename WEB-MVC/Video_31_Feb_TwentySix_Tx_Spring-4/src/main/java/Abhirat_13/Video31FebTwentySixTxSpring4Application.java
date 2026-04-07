package Abhirat_13;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import Abhirat_13.service.EmployeeService;

@SpringBootApplication
public class Video31FebTwentySixTxSpring4Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Video31FebTwentySixTxSpring4Application.class, args);
		
		EmployeeService bean = context.getBean(EmployeeService.class);
		
		//bean.saveEmployee();
		
		bean.getEmp();
	}

}
