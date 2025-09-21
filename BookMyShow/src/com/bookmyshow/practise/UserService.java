package com.bookmyshow.practise;

import java.util.HashMap;

public class UserService {
	
	//As a userservice we need to register & login here 
	
	/*registerUser() -> using hashmap to register user 
	loginUser()*/

	HashMap<Integer, User> hmap = new HashMap<>();
	
	public boolean registerUser(int userId, String name, String email, int phoneNo, String password){
	
		if(hmap.containsKey(userId)) {
			System.out.println("UserId already exists");
			return false;
		}
		
		User user = new User(userId, name, email, phoneNo, password);
		hmap.put(userId, user);
		
		System.out.println("User " + hmap.get(userId).getName() + " registered");
		return true;
	}
	
	public boolean loginUser(int userId, String password) {
		if(!hmap.containsKey(userId)) {
			System.out.println("Userid not exist!");
			return false;
		}
		
		User user = hmap.get(userId);
		if(user.getUserId() == userId && user.getPassword() == password) {
			System.out.println("Login Success!");
			return true;
		}
		System.out.println("Wrong Password!");
		return false; 
	}
}
