package jdbc.miniproject;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateStudent {

	public void update() {

		Scanner sc = new Scanner(System.in);

		String sql = "update student set stdname=?, stdmail=?, stddob=? where stdId=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			System.out.println("Enter Student ID:");
			String id = sc.next();

			System.out.println("Enter New Name:");
			String name = sc.next();

			System.out.println("Enter New Email:");
			String email = sc.next();

			System.out.println("Enter New DOB (yyyy-mm-dd):");
			String dob = sc.next();

			Date sdob = Date.valueOf(dob);

			ps.setString(1, name);
			ps.setString(2, email);
			ps.setDate(3, sdob);
			ps.setString(4, id);

			int i = ps.executeUpdate();

			if (i > 0)
				System.out.println("Student Updated Successfully");
			else
				System.out.println("Student Not Found");

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
}
