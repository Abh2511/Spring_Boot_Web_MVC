package Abhirat_02.Service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Abhirat_02.Entity.Product;
import Abhirat_02.Repo.ProductRepo;
//import sun.security.util.math.intpoly.P256OrderField;

@Servicee
public class ProductService {
	
	@Autowired
	private ProductRepo repo;
	
	public void getProducts()
	{
		List<Product> findAll = repo.findAll();
		
		findAll.forEach(System.out::println);
	}
	public void saveProduct()
	{
		Product p1 = new Product();
		p1.setCategory("COMPUTERS");
		p1.setName("Mouse");
		p1.setPrice(1000.00);
		
		Product p2 = new Product();
		p2.setCategory("COMPUTERS");
		p2.setName("KeyBoard");
		p2.setPrice(2000.00);
		
		Product p3 = new Product();
		p3.setCategory("COMPUTERS");
		p3.setName("RAM");
		p3.setPrice(3000.00);
		
		Product p4 = new Product();
		p4.setCategory("COMPUTERS");
		p4.setName("Monitor");
		p4.setPrice(1000.00);
		
		repo.saveAll(Arrays.asList(p1,p2,p3,p4));
		
	}
	

}
