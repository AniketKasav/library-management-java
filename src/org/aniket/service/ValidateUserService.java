package org.aniket.service;

import org.aniket.dashboard.AdminDashboard;
import org.aniket.dashboard.UserDashboard;
import org.aniket.model.UserModel;
import org.aniket.dashboard.AdminDashboard;
import org.aniket.dashboard.UserDashboard;
import org.aniket.model.MemberModel;
import org.aniket.model.UserModel;
public class ValidateUserService {
	UserModel user;
	private BookService bookService;
    private MemberService memService;

    public ValidateUserService(
            BookService bookService,
            MemberService memService) {

        this.bookService = bookService;
        this.memService = memService;
    }
	public void validateUser(UserModel user) {
		this.user=user;
		if(user.getEmail().equals("admin@gmail.com") && user.getContact().equals("12345")) {
			AdminDashboard AdminDashboard=new AdminDashboard(bookService, memService);
		}else {
			MemberModel m=memService.getUserByEmail(user.getEmail());
			if(m!=null && user.getEmail().equals(m.getEmail()) && user.getContact().equals(m.getContact())) {
				 System.out.println("Member Login Successfully...");
				UserDashboard UserDashboard=new UserDashboard(memService,bookService,m);
			}else {
				System.out.println("Please Enter the valid username or password");
			}
		}
	}
}
