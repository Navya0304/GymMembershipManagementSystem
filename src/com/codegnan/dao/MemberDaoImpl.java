package com.codegnan.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import com.codegnan.model.Member;
import java.util.List;

import com.codegnan.exceptions.MemberNotFoundException;
import com.codegnan.model.Member;
import com.codegnan.util.GymDBUtil;

public class MemberDaoImpl implements MemberDao {

	@Override
	public void save(Member member) {
		// TODO Auto-generated method stub
		 String sql = "INSERT INTO members(id, name, membershipType, startDate, fees) VALUES (?, ?, ?, ?, ?)";
	        try (Connection con = GymDBUtil.getConnection();
	             PreparedStatement pst = con.prepareStatement(sql)) {
	            pst.setInt(1, member.getId());
	            pst.setString(2, member.getName());
	            pst.setString(3, member.getMembershipType());
	            pst.setDate(4, Date.valueOf(member.getStartDate()));
	            pst.setDouble(5, member.getFees());
	            pst.executeUpdate();
	            System.out.println("Member saved: " + member);
	        } catch (SQLException e) {
	            System.out.println("Save failed: " + e.getMessage());
	        }
	}

	@Override
	public List<Member> findAll() {
		 List<Member> list = new ArrayList<>();
	     String sql = "SELECT * FROM members";
	     try(
	        Connection con = GymDBUtil.getConnection();
	        PreparedStatement pst = con.prepareStatement(sql)) {
	        ResultSet rs = pst.executeQuery();
	        while (rs.next()) {
	            Member member = new Member(
	            rs.getInt("id"),
			    rs.getString("name"),
				rs.getString("membershipType"),
			    rs.getDate("startDate").toLocalDate(),
				rs.getDouble("fees"));
	            list.add(member);
	         }
	      }catch(SQLException e) {
	            System.out.println("Fetch all members failed: " + e.getMessage());
	        }
	        return list;	
	}

	@Override
	public Member findById(int id) throws MemberNotFoundException {
		String sql = "SELECT * FROM members WHERE id=?";
        try (Connection con = GymDBUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return new Member(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("membershipType"),
                        rs.getDate("startDate").toLocalDate(),
                        rs.getDouble("fees"));
            }else {
                throw new MemberNotFoundException("Member ID not found: " + id);
            }
        }catch (SQLException e) {
            throw new MemberNotFoundException("Database error: " + e.getMessage());
        }
    }

	@Override
	public void update(Member member) throws MemberNotFoundException {
		
		String sql = "UPDATE members SET name=?, membershipType=?, startDate=?, fees=? WHERE id=?";
        try (Connection con = GymDBUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, member.getName());
            pst.setString(2, member.getMembershipType());
            pst.setDate(3, Date.valueOf(member.getStartDate()));
            pst.setDouble(4, member.getFees());
            pst.setInt(5, member.getId());
            int rowsAffected = pst.executeUpdate();
            if(rowsAffected == 0) {
                throw new MemberNotFoundException("Member ID not found for update: " + member.getId());
            }else {
                System.out.println("Update successful: " + member);
            }
        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
        }
	}

	@Override
	public void deleteById(int id) throws MemberNotFoundException {
		 String sql = "DELETE FROM members WHERE id=?";
	        try (Connection con = GymDBUtil.getConnection();
	             PreparedStatement pst = con.prepareStatement(sql)) {
	            pst.setInt(1, id);
	            int rowsAffected = pst.executeUpdate();
	            if (rowsAffected == 0) {
	                throw new MemberNotFoundException("Member ID not found for deletion: " + id);
	            } else {
	                System.out.println("Member deleted: " + id);
	            }
	        }catch(SQLException e) {
	        	System.out.println("Deletion failed:"+e.getMessage());
	        }
	}
}
