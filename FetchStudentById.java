package jdbc.miniproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class FetchStudentById {

	public void fetch() {

		Scanner sc = new Scanner(System.in);
		String sql = "select * from student where stdId=?";

		try (Connection con = DBConnection.getConnection();

				PreparedStatement ps = con.prepareStatement(sql)) {

			System.out.println("Enter Student ID:");
			String id = sc.next();

			ps.setString(1, id);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				System.out.println(
						rs.getString(1) + " | " + rs.getString(2) + " | " + rs.getString(3) + " | " + rs.getDate(4));
			} else {
				System.out.println("Student Not Found");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		
	}
}
