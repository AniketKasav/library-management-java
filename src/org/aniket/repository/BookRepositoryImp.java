package org.aniket.repository;

import org.aniket.model.BookModel;

public class BookRepositoryImp implements BookRepository {
	

	BookModel model[];
	int index;
	public BookRepositoryImp(){
		model=new BookModel[5];
		index=0;
	}
	
	@Override
	public boolean isAddBook(BookModel model) {
		if(index<5) {
			model.setId(index+1);
			this.model[index]=model;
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
	
}
