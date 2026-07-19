package org.aniket.client;

import org.aniket.service.*;

import java.util.*;

import org.aniket.model.AdminModel;
import org.aniket.model.MemberModel;
import org.aniket.model.UserModel;
import org.aniket.repository.*;
import org.aniket.service.BookServiceImp;
import org.aniket.service.MemberService;
import org.aniket.service.MemberServiceImp;
import org.aniket.service.ValidateUserService;

public class LibraryManagementSystem {

	public static void main(String[] args) {
		BookRepository bookRepo = new BookRepositoryImp();
		MemberRepository memRepo = new MemberRepositoryImp();

		BookService bookService = new BookServiceImp(bookRepo);
		MemberService memService = new MemberServiceImp(memRepo, bookRepo);
		
		
		Scanner sc = new Scanner(System.in);
		UserModel user=null;
		ValidateUserService userService=new ValidateUserService(bookService,memService);
		System.out.println("Library Management System");
		do {System.out.println("-----------------------------------------------------------------------------------------");
			System.out.println("1. Admin Login");
			System.out.println("2. Member Login");
			System.out.println("Enter Your Chioce");
			System.out.println("-----------------------------------------------------------------------------------------");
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
