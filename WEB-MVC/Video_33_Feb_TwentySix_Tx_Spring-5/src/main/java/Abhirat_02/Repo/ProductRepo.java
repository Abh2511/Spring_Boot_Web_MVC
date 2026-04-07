package Abhirat_02.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import Abhirat_02.Entity.Product;

public interface ProductRepo extends JpaRepository<Product ,Integer>{

}
