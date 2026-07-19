package org.aniket.service;

import org.aniket.model.BookModel;
import org.aniket.repository.*;

public class BookServiceImp implements BookService{
	BookModel model[];
	private BookRepository bookRepo;
	
	public BookServiceImp(BookRepository bookRepo) {
        this.bookRepo = bookRepo;
    }
	
	@Override
	public int getLibraryCapacity() {
		return bookRepo.getAllBook().length;
	}
	
	@Override
	public boolean isAddBook(BookModel model) {
		if(model.getName().length()==0 || model.getAuthor().length()==0) {
			return false;
		}
		else {
			return bookRepo.isAddBook(model);
		}
		
	}
	@Override
	public void showBook() {
		BookModel model[]=bookRepo.getAllBook();
		int count=0;
		System.out.println("-----------------------------------------------------------------------------------------");
		System.out.println("ID\tNAME\tAUTHOR\tPRICE\tSTATUS");
		System.out.println("-----------------------------------------------------------------------------------------");
		for(int i=0;i<model.length;i++) {
			BookModel m=model[i];
			if(m!=null) {
				String status="";
				if(!m.isAllocated()) {
					status="Available";
				}else {
					status="allocated";
				}
				System.out.println(m.getId()+"\t"+m.getName()+"\t"+m.getAuthor()+"\t"+m.getPrice()+"\t"+status);
				++count;
			}
		}
		System.out.println("-----------------------------------------------------------------------------------------");
		System.out.println("space for adding new books "+(model.length-count));
		System.out.println("-----------------------------------------------------------------------------------------");
	}
	@Override
	public void deleteBook(int id) {
		BookModel arr[]=bookRepo.getAllBook();
		boolean flag=false;
		for(int i=0;i<arr.length;i++) {
			BookModel model=arr[i];
			if(arr[i]!=null && model.getId()==id) {
				for(int j=i;j<arr.length-1;j++) {
					arr[j]=arr[j+1];
				}
				flag=true;
				break;
			}
		}
		if(flag) {
			arr[arr.length-1]=null;
			System.out.println("Book deleted successfully");
		}else {
			System.out.println("Invalid id try again");
		}
		
		
	}
	@Override
	public void searchBook(int id) {
		BookModel[] arr=bookRepo.getAllBook();
		boolean flag=false;
		System.out.println("-----------------------------------------------------------------------------------------");
		System.out.println("ID\tNAME\tAUTHOR\tPRICE\tSTATUS");
		System.out.println("-----------------------------------------------------------------------------------------");
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=null && arr[i].getId()==id) {
				String status="";
				if(!arr[i].isAllocated()) {
					status="Available";
				}else {
					status="allocated";
				}
				System.out.println(arr[i].getId()+"\t"+arr[i].getName()+"\t"+arr[i].getAuthor()+"\t"+arr[i].getPrice()+"\t"+status);
				flag=true;
				break;
			}
		}
		System.out.println("-----------------------------------------------------------------------------------------");
		if(!flag)System.out.println("Invalid id try again");
		System.out.println("-----------------------------------------------------------------------------------------");
	}
	@Override
	public void updateBook(int id,BookModel book) {
		BookModel[] arr=bookRepo.getAllBook();
		boolean flag=false;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=null && arr[i].getId()==id) {
				book.setId(i+1);
				arr[i]=book;
				flag=true;
				break;
			}
		}
		System.out.println("-----------------------------------------------------------------------------------------");
		if(flag) {
			System.out.println("Book updated successfully");
		}else {
			System.out.println("Invalid id try again");
		}
		System.out.println("-----------------------------------------------------------------------------------------");
	}
	
	
	
}
