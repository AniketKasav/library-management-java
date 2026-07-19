package org.aniket.model;

import org.aniket.repository.BookRepositoryImp;

public class MemberModel extends UserModel {
	
	private int deposite;
	private int bookCount;
	private int bookCharges;
	int index=0;
	int historyIndex=0;
	
	private BookModel book[]=new BookModel[BookRepositoryImp.getTotalBookCount()];
	private BookModel historyBook[]=new BookModel[BookRepositoryImp.getTotalBookCount()];
	
	public BookModel[] getHistoryBook() {
		return historyBook;
	}

	public void setHistoryBook(BookModel historyBook) {
		this.historyBook[historyIndex] = historyBook;
		historyIndex++;
	}

	public MemberModel(int id,String name,String email,String contact) {
		super(id,name,email,contact);
	}
	
	public MemberModel(String email,String contact) {
		super(email,contact);
		//System.out.println("Member Login Successfully...");
		int libSize=BookRepositoryImp.getTotalBookCount();
		book=new BookModel[libSize];
		historyBook=new BookModel[libSize];
		
	}
	
	public int getDeposite() {
		return deposite;
	}

	public void setDeposite(int deposite) {
		this.deposite = deposite;
	}

	public BookModel[] getBook() {
		return book;
	}

	public void setBook(BookModel book) {
		this.book[index]=book;
		index++;
	}

	public int getBookCount() {
		return bookCount;
	}

	public void setBookCount(int bookCount) {
		this.bookCount = bookCount;
	}

	public int getBookCharges() {
		return bookCharges;
	}

	public void setBookCharges(int bookCharges) {
		this.bookCharges = bookCharges;
	}
	
	public MemberModel() {
		
	}
	
	
}
