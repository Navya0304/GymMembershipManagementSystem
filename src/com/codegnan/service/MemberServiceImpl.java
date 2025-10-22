package com.codegnan.service;

import java.util.List;
import com.codegnan.dao.MemberDao;
import com.codegnan.dao.MemberDaoImpl;
import com.codegnan.exceptions.MemberNotFoundException;
import com.codegnan.model.Member;
import com.codegnan.exceptions.MemberNotFoundException;
import com.codegnan.model.Member;

public class MemberServiceImpl implements MemberService {
	
	MemberDao dao = new MemberDaoImpl();

	@Override
	public void addMember(Member member) {
		dao.save(member);
		
	}

	@Override
	public List<Member> getAllMembers() {
		return dao.findAll();
	}

	@Override
	public Member getMemberById(int id) throws MemberNotFoundException {
		return dao.findById(id);
	}

	@Override
	public void updateMember(Member member) throws MemberNotFoundException {
		dao.update(member);
		
	}

	@Override
	public void deleteMemberById(int id) throws MemberNotFoundException {
		dao.deleteById(id);
		
	}
	

}
