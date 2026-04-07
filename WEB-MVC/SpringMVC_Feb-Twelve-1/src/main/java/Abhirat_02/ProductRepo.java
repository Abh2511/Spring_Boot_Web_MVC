package Abhirat_02;

import org.springframework.data.jpa.repository.JpaRepository;

import Abhirat_02.Binding.Product;

public interface ProductRepo extends JpaRepository<Product,Integer> 
{

}
