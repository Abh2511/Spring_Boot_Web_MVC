package Abhirat_02;

import org.springframework.data.jpa.repository.JpaRepository;

import Abhirat_02.Entity.Product;

public interface ProductRepository extends JpaRepository<Product,String> 
{
	

}
