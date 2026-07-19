package org.aniket.service;
import org.aniket.dashboard.AdminDashboard;
import org.aniket.dashboard.UserDashboard;
import org.aniket.model.MemberModel;
import org.aniket.model.UserModel;
import org.aniket.model.BookModel;
import org.aniket.model.MemberModel;
import org.aniket.repository.*;

public class MemberServiceImp implements MemberService {

	private MemberRepository memRepo ;
	private BookRepository bookRepo ;
	
	int index = 0;
	public MemberServiceImp(MemberRepository memRepo,BookRepository bookRepo) {
        this.memRepo = memRepo;
        this.bookRepo = bookRepo;
      
    }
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
		System.out.println("-----------------------------------------------------------------------------------------------------------------");
		System.out.println( "ID\tNAME\t\tEMAIL\t\t\tCONTACT\t\tDEPOSIT\tBOOKCOUNT\tCHARGES\tREMAIN DEPOSIT");
		for (int i = 0; i < m.length; i++) {
			if (m[i] != null) {
				System.out.println("-----------------------------------------------------------------------------------------------------------------");
				System.out.println(
		                m[i].getId() + "\t" +
		                m[i].getName() + "\t\t" +
		                m[i].getEmail() + "\t\t" +
		                m[i].getContact() + "\t" +
		                m[i].getDeposite() + "\t" +
		                m[i].getBookCount() + "\t\t" +
		                m[i].getBookCharges() + "\t" +
		                (m[i].getDeposite() - m[i].getBookCharges())
		            );
			}
		}
		System.out.println("-----------------------------------------------------------------------------------------------------------------");

	}

	public void showMemberWiseBooksDetails() {
		MemberModel[] m = memRepo.getAllMember();
		for (int i = 0; i < m.length; i++) {
			if (m[i] != null) {
				System.out.println("----------------------------------------------------------------------------");
				System.out.print("Member Nane :");
				System.out.println(m[i].getName());
				System.out.println("----------------------------------------------------------------------------");
				System.out.println("NAME\tAUTHOR\tPRICE");
				BookModel[] bm = m[i].getBook();
				for (int j = 0; j < bm.length; j++) {
					if (bm[j] != null) {
						System.out.println(bm[j].getName() + "\t" + bm[j].getAuthor() + "\t" + bm[j].getPrice());
					}
				}
			}
		}
		System.out.println("----------------------------------------------------------------------------");
	}

	private MemberModel getMember(int memId) {
		MemberModel[] m = memRepo.getAllMember();
		for (int i = 0; i < m.length; i++) {
			if (m[i] != null && m[i].getId() == memId) {
				return m[i];
			}
		}

		return null;
	}

	private BookModel getBook(int bookId) {
		BookModel[] b = bookRepo.getAllBook();
		for (int i = 0; i < b.length; i++) {
			if (b[i] != null && b[i].getId() == bookId) {
				return b[i];
			}
		}

		return null;
	}

	@Override
	public boolean isAllocateBook(int bookId, int memId) {
		MemberModel m = this.getMember(memId);
		BookModel b = this.getBook(bookId);
		System.out.println("M is " + m);
		System.out.println("B is " + b);
		if (m != null && b != null) {
			System.out.println("Book status = " + b.isAllocated());
			if (!b.isAllocated()) {
				b.setAllocated(true);
				m.setBook(b);
				m.setHistoryBook(b);
				return true;
			}
		}
		return false;
	}

	@Override
	public void showAvailableBooks() {
		BookModel[] b = bookRepo.getAllBook();
		System.out.println("----------------------------------------------------------------------------");
		System.out.println("ID\tNAME\tAUTHOR\tPRICE\tSTATUS");
		System.out.println("----------------------------------------------------------------------------");
		for (int i = 0; i < b.length; i++) {
			if (b[i] != null && !b[i].isAllocated()) {
				String status="Available";
				System.out.println(
						b[i].getId() + "\t" + b[i].getName() + "\t" + b[i].getAuthor() + "\t" + b[i].getPrice()+"\t"+status);
			}
		}
		System.out.println("----------------------------------------------------------------------------");

	}
	@Override
	public MemberModel getUserByEmail(String email) {
		MemberModel m[] = memRepo.getAllMember();
		for(int i=0;i<m.length;i++) {
			if(m[i]!=null && m[i].getEmail().equals(email)) {
				return m[i];
			}
		}
		return null;
	}
	
	
	@Override
	public void returnBook(int bookId,int memId) {
		MemberModel m = this.getMember(memId);
		BookModel b = this.getBook(bookId);
		if(m!=null && b!=null) {
			BookModel books[]=m.getBook();
			for(int i=0;i<books.length;i++) {
				if(books[i]!=null && books[i].getId()==bookId) {
					books[i].setAllocated(false);
					 for(int j=i;j<books.length-1;j++) {
		                    books[j]=books[j+1];
		                }
					 books[books.length - 1] = null;
					 System.out.println("Book returned successfully");
		             return;
				}
			}
			System.out.println("This book is not borrowed by this member");
		}else {
			System.out.println("Invalid book or member");
		}
	}
	@Override
	public void showBookHistory(int memId) {
		MemberModel m = getMember(memId);
		if(m==null) {
	        System.out.println("Member not found");
	        return;
	    }
		BookModel[] h=m.getHistoryBook();
		System.out.println("----------------------------------------------------------------------------");
		System.out.println("ID\tNAME\tAUTHOR\tPRICE");
		System.out.println("----------------------------------------------------------------------------");
		boolean flag=false;
		for(int i=0;i<h.length;i++) {
			if(h[i]!=null) {
				System.out.println(h[i].getId()+"\t"+h[i].getName()+"\t"+h[i].getAuthor()+"\t"+h[i].getPrice());
				flag=true;
			}
		}
		if(!flag) {
			System.out.println("No borrowing history found");
		}
		System.out.println("----------------------------------------------------------------------------");
	}

}
























