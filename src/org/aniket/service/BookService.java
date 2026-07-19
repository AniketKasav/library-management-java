package org.aniket.service;

import org.aniket.model.*;

public interface BookService {
	public boolean isAddBook(BookModel model);
	public void showBook();
	public void deleteBook(int id);
	public void searchBook(int id);
	public void updateBook(int id,BookModel model);
	public int getLibraryCapacity();
}
