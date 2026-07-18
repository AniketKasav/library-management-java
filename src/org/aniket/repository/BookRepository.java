package org.aniket.repository;

import org.aniket.model.BookModel;

public interface BookRepository {
	public boolean isAddBook(BookModel model);
	public BookModel[] getAllBook();
}
