package org.aniket.service;

import org.aniket.model.MemberModel;

public interface MemberService {
	public boolean isAddMember(MemberModel model);
	public void showMembers();
	public boolean isAllocateBook(int bookId,int memId);
	public void showMemberWiseBooksDetails();
}
