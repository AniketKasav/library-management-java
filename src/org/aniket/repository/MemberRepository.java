package org.aniket.repository;

import org.aniket.model.MemberModel;

public interface MemberRepository {
	public boolean isAddMember(MemberModel model);
	public MemberModel[] getAllMember();
}
