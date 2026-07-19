package org.aniket.service;

import org.aniket.model.BookModel;
import org.aniket.model.MemberModel;
import org.aniket.repository.*;

public class MemberServiceImp implements MemberService {

	private MemberRepository memRepo = new MemberRepositoryImp();
	private BookRepository bookRepo=new BookRepositoryImp();
	int index=0;
	@Override
	public boolean isAddMember(MemberModel model) {
		if (model.getDeposite() < 1000) {
			System.out.println("Deposite amount must be greater or equal to 1000");
			return false;
		}
		return memRepo.isAddMember(model);
	}

	@Override
	public void showMembers() {
		MemberModel[] m = memRepo.getAllMember();
		System.out.println("NAME\tCONTACT\tDEPOSIT\tBOOKCOUNT\tCHARGES\tREMAIN DEPOSIT");
		for (int i = 0; i < m.length; i++) {
			if (m[i] != null) {
				System.out.println(m[i].getId() + "\t" + m[i].getName() + "\t" + m[i].getEmail() + "\t"
						+ m[i].getContact() + "\t" + m[i].getDeposite() + "\t" + m[i].getBookCount() + "\t"
						+ m[i].getBookCharges() + "\t" +( m[i].getDeposite()-m[i].getBookCharges()));
			}
		}

	}
	
	public void showMemberWiseBooksDetails() {
		MemberModel[] m = memRepo.getAllMember();
		for(int i=0;i<m.length;i++) {
			if(m[i]!=null) {
				System.out.println(m[i].getName());
				System.out.println("==================================");
				BookModel[] bm=m[i].getBook();
				for(int j=0;j<bm.length;j++) {
					if(bm[j]!=null) {
						System.out.println(bm[j].getName()+"\t"+bm[j].getAuthor()+"\t"+bm[j].getPrice());
					}
				}
			}
		}
	}
	
	private MemberModel getMember(int memId) {
		MemberModel[] m=memRepo.getAllMember();
		for(int i=0;i<m.length;i++) {
			if(m[i]!=null && m[i].getId()==memId) {
				return m[i];
			}
		}
		
		return null;
	}
	
	private BookModel getBook(int bookId) {
		BookModel[] b=bookRepo.getAllBook();
		for(int i=0;i<b.length;i++) {
			if(b[i]!=null && b[i].getId()==bookId) {
				return b[i];
			}
		}
		
		return null;
	}
	
	@Override
	public boolean isAllocateBook(int bookId, int memId) {
		MemberModel m=this.getMember(memId);
		BookModel b=this.getBook(bookId);
		System.out.println("M is "+m);
		System.out.println("B is "+b);
		if(m!=null && b!=null) {
			System.out.println("Book status = " + b.isStatus());
			if(!b.isStatus()) {
				b.setStatus(true);
				m.setBook(b);
				return true;
			}
		}
		return false;
	}

}
