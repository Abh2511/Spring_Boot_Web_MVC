package Abhirat_02.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Abhirat_02.Entity.User;
import Abhirat_02.repo.UserRepo;
import Abhirat_02.utils.EmailUtils;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepo userRepo;
	
	
	@Autowired
	private EmailUtils emailUtils;
	
	@Override
	public boolean saveUser(User user)
	{
	  User savedUser = userRepo.save(user);
	  
	  if(savedUser.getUid()!=null)
	  {
		  String subject="Your Account Created - Abhirat ";
		  String body =" Welcome to the Board";
		  emailUtils.sendEmail(user.getEmail(),subject,body);
	  }
	  
		return false;
	}
	
	
	@Override
	public User getUser(String email,String pwd)
	{
		
		return userRepo.findByEmailAndPwd(email, pwd);
		
		
	}

}
