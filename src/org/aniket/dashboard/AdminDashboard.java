package org.aniket.dashboard;

import java.util.*;

import org.aniket.model.BookModel;
import org.aniket.service.*;

public class AdminDashboard {
	int choice;
	BookService BookService=new BookServiceImp();
	public AdminDashboard(){
		Scanner sc=new Scanner(System.in);
		do {
			System.out.println("1.ADD NEW BOOK");
			System.out.println("2.VIEW BOOKS");
			System.out.println("3.UPDATE BOOK");
			System.out.println("4.DELETE BOOK");
			System.out.println("5.SEARCH BOOK");
			System.out.println("6.ADD NEW MEMBER");
			System.out.println("7.VIEW ALL NUMBER");
			System.out.println("8.ISSUE BOOK TO MEMBER");
			System.out.println("9.COLLECT BOOK FROM MEMBER");
			System.out.println("Enter Your Choice");
			choice = sc.nextInt();
			sc.nextLine();
			switch(choice) {
			case 1:
				System.out.println("Enter book name author and price ");
				String name=sc.nextLine();
				String author=sc.nextLine();
				int price=sc.nextInt();
				sc.nextLine();
				BookModel model=new BookModel(name,author,price);
				boolean result=BookService.isAddBook(model);
				if(result) {
					System.out.println("New Book Added........");
				}else {
					System.out.println("Book cannot add because unsufficient space in rack");
				}
				break;
			
			case 2:
				BookService.showBook();
				break;
				
			case 3:
				System.out.println("Enter id of book you want to Update");
				int id=sc.nextInt();
				sc.nextLine();
				System.out.println("Enter the updated data - book name author and price ");
				name=sc.nextLine();
				author=sc.nextLine();
				price=sc.nextInt();
				sc.nextLine();
				model=new BookModel(name,author,price);
				BookService.updateBook(id,model);
				break;
				
			case 4:
				System.out.println("Enter id of book you want to delete");
				id=sc.nextInt();
				BookService.deleteBook(id);
				break;
				
			case 5:
				System.out.println("Enter id of book you want to search");
				id=sc.nextInt();
				BookService.searchBook(id);
			
			default:
				System.out.println("Wrong Choice");
			}
		}while(choice!=10);
		
	}
}
