package Abhirat_02;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import Abhirat_02.Service.ProductService;

@SpringBootApplication
public class Video33FebTwentySixTxSpring5Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Video33FebTwentySixTxSpring5Application.class, args);
		
		    ProductService beanProductService = context.getBean(ProductService.class);
		    beanProductService.saveProduct();
		    
		    beanProductService.getProducts();
	}

}
