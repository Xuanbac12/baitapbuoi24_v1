package crm_app10_v1.services;

import java.util.List;

import crm_app10_v1.repository.UserRepository;
import entity.User;

public class UserServices {
	
	private UserRepository userRepository = new UserRepository();
   
	public List<User> getAllUser(){
		return userRepository.findAll();
	}
}
