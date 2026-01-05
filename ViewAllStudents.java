package jdbc.miniproject;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewAllStudents {

	public void view() {

		String sql = "select * from student";

		try (Connection con = DBConnection.getConnection();
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery(sql)) {

			while (rs.next()) {
				System.out.println(
						rs.getString(1) + " | " + rs.getString(2) + " | " + rs.getString(3) + " | " + rs.getDate(4));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
