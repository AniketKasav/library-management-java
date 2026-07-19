package org.aniket.repository;

import org.aniket.model.BookModel;

public class BookRepositoryImp implements BookRepository {
	

	private static BookModel model[];
	int index;
	private static int bookSize=5;
	public BookRepositoryImp(){
		model=new BookModel[bookSize];
		index=0;
		//System.out.println("Library Capacity "+bookSize);
	}
	
	@Override
	public boolean isAddBook(BookModel model) {
		if(index<5) {
			model.setId(index+1);
			BookRepositoryImp.model[index]=model;
			index++;
			return true;
		}else {
			return false;
		}
	}

	@Override
	public BookModel[] getAllBook() {
		return model;
	}
	
	public static int getTotalBookCount() {
		return bookSize;
	}
	
}
