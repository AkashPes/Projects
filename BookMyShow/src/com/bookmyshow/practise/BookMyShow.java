package com.bookmyshow.practise;

public class BookMyShow {
	
	public static void main(String[] args) {
		//(int userId, String name, String email, int phoneNo, String password)
		UserService userService = new UserService();
		
		//user registration
		userService.registerUser(1,"Akash", "akash@gmail.com",8904,"Akash@19"); //Success
		//userService.registerUser(1,"Akash", "akash@gmail.com",8904,"Akash@19"); //Fail
		
		//Usre Login
		userService.loginUser(1, "Akash@19");
		//userService.loginUser(1, "Aks");
	}
}