package org.aniket.model;


public class MemberModel extends UserModel {
	
	public MemberModel(int id,String name,String email,String contact) {
		super(id,name,email,contact);
	}
	
	public MemberModel(String email,String contact) {
		super(email,contact);
	}
	
	public MemberModel() {
		
	}
}
