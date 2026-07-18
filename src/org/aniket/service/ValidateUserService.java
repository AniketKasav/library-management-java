package org.aniket.service;

import org.aniket.dashboard.AdminDashboard;
import org.aniket.dashboard.UserDashboard;
import org.aniket.model.UserModel;

public class ValidateUserService {
	UserModel user;
	public void validateUser(UserModel user) {
		this.user=user;
		if(user.getEmail().equals("admin@gmail.com") && user.getContact().equals("12345")) {
			System.out.println("Admin login done ");
			AdminDashboard AdminDashboard=new AdminDashboard();
		}else if(user.getEmail().equals("user@gmail.com") && user.getContact().equals("54321")) {
			System.out.println("user login done ");
			UserDashboard UserDashboard=new UserDashboard();
		}else {
			System.out.println("Invalide username and password");
		}
	}
}
