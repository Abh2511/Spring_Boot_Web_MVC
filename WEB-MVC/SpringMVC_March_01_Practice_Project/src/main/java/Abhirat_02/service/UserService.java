package Abhirat_02.service;

import Abhirat_02.Entity.User;

public interface UserService {
	
	public boolean saveUser(User user);
	
	public User getUser(String email , String pwd);
	

}
