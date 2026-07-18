package org.aniket.client;

import java.util.*;

import org.aniket.model.AdminModel;
import org.aniket.model.MemberModel;
import org.aniket.model.UserModel;
import org.aniket.service.ValidateUserService;

public class LibraryManagementSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		UserModel user=null;
		ValidateUserService userService=new ValidateUserService();
		System.out.println("Library Management System");
		do {
			System.out.println("1. Admin Login");
			System.out.println("2. Member Login");
			System.out.println("Enter Your Chioce");
			int choice = sc.nextInt();
			sc.nextLine();
			System.out.println("Enter Username and Password");
			String email=sc.nextLine();
			String contact=sc.nextLine();
			switch (choice) {
			case 1:
				user=new AdminModel(email,contact);
				userService.validateUser(user);
				break;
			case 2:
				user=new MemberModel(email,contact);
				userService.validateUser(user);
				break;
			default:
				System.out.println("Wrong choice try again !!");
			}

		} while (true);
		
	}

}
