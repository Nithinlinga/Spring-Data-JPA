package com.cts.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.cts.enitity.Users;
import com.cts.repository.UserRepository;

@Repository
public class UsersDAO {

	@Autowired
	private UserRepository userRepo;
	public void addUser(Users user) {
		userRepo.save(user);
		
	}
	public List<Users> getAllUsers(){
		
		return userRepo.findAll();
	}
	
	public Users getUserById(int id) {
		
		Users user= userRepo.findById(id).orElse(null);
		
		return user;
	}
	
	
	
	
	
}
