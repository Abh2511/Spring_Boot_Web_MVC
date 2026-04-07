package Abhirat_02.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import Abhirat_02.Entity.User;

public interface UserRepo extends JpaRepository<User, Integer>
{
	
	public User findByEmailAndPwd(String email , String pwd);

}
