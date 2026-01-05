package jdbc.miniproject;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AddStudent {

	public void add() {

		Scanner sc = new Scanner(System.in);
		String sql = "insert into student values (?,?,?,?)";

		try (Connection con = DBConnection.getConnection();

				PreparedStatement ps = con.prepareStatement(sql)) {

			System.out.println("Enter ID:");
			String id = sc.next();

			System.out.println("Enter Name:");
			String name = sc.next();

			System.out.println("Enter Email:");
			String email = sc.next();

			System.out.println("Enter DOB (yyyy-mm-dd):");
			String dob = sc.next();

			Date sdob = Date.valueOf(dob);

			ps.setString(1, id);
			ps.setString(2, name);
			ps.setString(3, email);
			ps.setDate(4, sdob);

			int i = ps.executeUpdate();
			if (i > 0)
				System.out.println("Student Added Successfully");

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
}
