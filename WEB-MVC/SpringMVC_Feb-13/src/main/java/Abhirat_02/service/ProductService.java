package Abhirat_02.service;

import java.util.List;

import Abhirat_02.Entity.Product;

public interface ProductService {
	
	
	public boolean saveProduct(Product p);
    
	public List<Product> getAllProducts();

}
