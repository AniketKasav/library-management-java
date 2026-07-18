package org.aniket.model;

public class AdminModel extends UserModel {
	private int sal;
	private String addDoc;
	
	public AdminModel(int id,String name,String email,String contact) {
		super(id,name,email,contact);
	}
	
	public AdminModel(String email,String contact) {
		super(email,contact);
	}
	
	public AdminModel() {
		
	}
	
	
	public int getSal() {
		return sal;
	}

	public void setSal(int sal) {
		this.sal = sal;
	}

	public String getAddDoc() {
		return addDoc;
	}

	public void setAddDoc(String addDoc) {
		this.addDoc = addDoc;
	}
}
