package org.aniket.repository;

import org.aniket.model.MemberModel;

public class MemberRepositoryImp implements MemberRepository{

	private static MemberModel memDatabase[];
	private  int index;
	public MemberRepositoryImp(){
		memDatabase=new MemberModel[3];
		index=0;
	}
	@Override
	public boolean isAddMember(MemberModel model) {                           
		
		if(index<3) {
			model.setId(index+1);
			memDatabase[index]=model;
			index++;
			return true;
		}else {
			return false;
		}
	}
	@Override
	public MemberModel[] getAllMember() {
		return memDatabase;
	}

}
