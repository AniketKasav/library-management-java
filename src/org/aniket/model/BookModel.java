package org.aniket.model;

public class BookModel {
	private int id;
	private String name;
	private String author;
	private int price;
	private boolean allocated;
	

	

	public boolean isAllocated() {
		return allocated;
	}

	public void setAllocated(boolean allocated) {
		this.allocated = allocated;
	}

	public BookModel(){
		
	}
	
	public BookModel(String name,String author,int price) {
		this.name=name;
		this.author=author;
		this.price=price;
	}
	
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}
}
