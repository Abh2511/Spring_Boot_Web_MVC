package Abhirat_02.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Abhirat_02.Binding.Product;

@Service
public class ProductService {
	
	@Autowired
	private Product product;
	
	
	public boolean saveProduct(Product p)
	{
		Product obj = new Product();
		
		obj.setPid(2);
		obj.getPname("Mobile");
		obj.getPrice(22000);
		obj.getQty(3);
		
		ret
		
	}
	
	

}
