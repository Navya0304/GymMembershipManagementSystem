package com.codegnan.controller;

import java.time.LocalDate;
import java.util.List;
import com.codegnan.exceptions.MemberNotFoundException;
import com.codegnan.model.Member;
import com.codegnan.service.MemberService;
import com.codegnan.service.MemberServiceImpl;


public class MemberApp {

	public static void main(String[] args) {
		MemberService service = new MemberServiceImpl();

        // Add members
        service.addMember(new Member(301, "Sai", "Monthly", LocalDate.of(2025, 10, 1), 1500));
        service.addMember(new Member(302, "Sudha", "Quarterly", LocalDate.of(2025, 9, 15), 4000));
        service.addMember(new Member(303, "David", "Yearly", LocalDate.of(2025, 1, 10), 15000));
        service.addMember(new Member(304, "Manaswini", "Monthly", LocalDate.of(2025, 10, 5), 1500));
        service.addMember(new Member(305, "Bharath", "Quarterly", LocalDate.of(2025, 8, 20), 4000));
        service.addMember(new Member(306, "Gopi", "Quarterly", LocalDate.of(2025, 8, 15), 4000));

        System.out.println("Members saved successfully in database:");

        System.out.println("ID\tNAME\tMEMBERSHIP_TYPE\tSTART_DATE\tFEES");
        System.out.println("======================================================");
        List<Member> allMembers = service.getAllMembers();
        for (Member member : allMembers) {
            System.out.println(member);
        }

        // Fetch by ID
        System.out.println("Fetch member with id 302");
        try {
            Member fetchedMember = service.getMemberById(302);
            System.out.println("Found: " + fetchedMember);
        } catch (MemberNotFoundException e) {
            e.printStackTrace();
        }

        // Update member with id 303
        System.out.println("Update member with id 303");
        try {
            service.updateMember(new Member(303, "Navya", "Yearly", LocalDate.of(2025, 1, 10), 16000));
            System.out.println("Member successfully updated. Check your database records.");
        } catch (MemberNotFoundException e) {
            e.printStackTrace();
        }

        // Delete member by id 301
        try{
            service.deleteMemberById(301);
            System.out.println("Member deleted successfully. Check your database records:");
        }catch(MemberNotFoundException e){
            e.printStackTrace();
        }
	}
}
