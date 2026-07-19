package org.aniket.dashboard;

import java.util.Scanner;
import org.aniket.service.MemberService;
import org.aniket.model.MemberModel;
import org.aniket.service.BookService;

public class UserDashboard {
	
	MemberService memService;
	BookService bookService;
	MemberModel loggedMember;
	
	public UserDashboard(MemberService memService,BookService bookService,MemberModel m){
		this.memService = memService;
		this.bookService=bookService;
		this.loggedMember=m;
		int choice;
		Scanner sc=new Scanner(System.in);
		do {
			System.out.println("Library Capacity "+bookService.getLibraryCapacity());
			System.out.println("1.VIEW AVAILABLE BOOKS");
			System.out.println("2.SEARCH BOOK");
			System.out.println("3.BORROW BOOK");
			System.out.println("4.RETURN BOOK");
			System.out.println("5.VIEW BOOK HISTORY");
			System.out.println("6.EXIT");
			System.out.println("Enter your choice :");
			choice=sc.nextInt();
			sc.nextLine();
			
			switch(choice) {
			
			case 1:
				memService.showAvailableBooks();
				break;
				
			case 2:
				System.out.println("Enter id of book you want to search");
				int id=sc.nextInt();
				bookService.searchBook(id);
				break;
				
			case 3:
				System.out.println("Enter Book ID you want to borrow");
				int bookId=sc.nextInt();
				boolean result=memService.isAllocateBook(bookId,loggedMember.getId());
			    if(result) {
			        System.out.println("Book borrowed successfully");
			    } else {
			        System.out.println("Book is not available or invalid Book ID");
			    }
				break;
				
			case 4:
				System.out.println("Enter id of book you want to search");
				id=sc.nextInt();
				memService.returnBook(id,loggedMember.getId());
				break;
			case 5:
				memService.showBookHistory(loggedMember.getId());
				break;
			default :
				System.out.println("Return to login page");		
			}	
		}while(choice!=6);
	}
}
