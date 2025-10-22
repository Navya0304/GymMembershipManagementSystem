package com.codegnan.dao;

import java.util.List;

import com.codegnan.exceptions.MemberNotFoundException;
import com.codegnan.model.Member;

public interface MemberDao {
	void save(Member member);
	List<Member> findAll();
	Member findById(int id) throws MemberNotFoundException;
	void update(Member member) throws MemberNotFoundException;
	void deleteById(int id) throws MemberNotFoundException;
	

}
