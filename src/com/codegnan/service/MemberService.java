package com.codegnan.service;

import java.util.List;

import com.codegnan.exceptions.MemberNotFoundException;
import com.codegnan.model.Member;

public interface MemberService {
	void addMember(Member member);
	List<Member>getAllMembers();
	Member getMemberById(int id) throws MemberNotFoundException;
	void updateMember(Member member) throws MemberNotFoundException;
	void deleteMemberById(int id) throws MemberNotFoundException;
	

}
