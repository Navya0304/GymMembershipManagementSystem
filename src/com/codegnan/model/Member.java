package com.codegnan.model;

import java.time.LocalDate;

public class Member {
	private int id;
	private String name;
	private String membershipType;
	private LocalDate startDate;
	private double fees;
	
	public Member() {
		super();
	}

	public Member(int id, String name, String membershipType, LocalDate startDate, double fees) {
		super();
		this.id = id;
		this.name = name;
		this.membershipType = membershipType;
		this.startDate = startDate;
		this.fees = fees;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMembershipType() {
		return membershipType;
	}

	public void setMembershipType(String membershipType) {
		this.membershipType = membershipType;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public double getFees() {
		return fees;
	}

	public void setFees(double fees) {
		this.fees = fees;
	}

	@Override
	public String toString() {
		return "Member [id=" + id + ", name=" + name + ", membershipType=" + membershipType + ", startDate="
				+ startDate + ", fees=" + fees + "]";
	}
	
	

}
