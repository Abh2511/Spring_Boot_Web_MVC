package Abhirat_02.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Abhirat_02.ProductRepository;
import Abhirat_02.Entity.Product;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository repository;
	
	public void saveProduct(Product product)
	{
		repository.save(product);
	}
	
	public List<Product> getAllProducts() {
        return repository.findAll();
    }

}
