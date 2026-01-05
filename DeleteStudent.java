package jdbc.miniproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteStudent {

	public void delete() {

		Scanner sc = new Scanner(System.in);
		String sql = "delete from student where stdId=?";

		try (Connection con = DBConnection.getConnection();

				PreparedStatement ps = con.prepareStatement(sql)) {

			System.out.println("Enter Student ID to delete:");
			String id = sc.next();

			ps.setString(1, id);

			int i = ps.executeUpdate();
			if (i > 0)
				System.out.println("Student Deleted Successfully");
			else
				System.out.println("Student Not Found");

		} catch (Exception e) {
			e.printStackTrace();

		}
		
	}
}
