package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DB {

	public static void main(String[] args) {

		String url = ("jdbc:mysql://localhost:3306/reservation");
		String UserName = ("TrainBook");
		String Password = ("TrainBook");
		String Query = ("select * from customer");

		String url1 = ("jdbc:mysql://localhost:3306/practice");
		String UserName1 = ("Akash");
		String Password1 = ("Akash");
		String Query1 = ("create table emp (id int not null auto_increment primary key, name varchar(45) not null, occupation varchar(45) not null, age int not null);");

		try {

			Connection con = DriverManager.getConnection(url1, UserName1, Password1);
			Statement st = con.createStatement();
			System.out.println("Succsesfully Connect to DB");

//			ResultSet res = st.executeQuery(Query1);
//
//			while (res.next()) {
//
//				System.out.println(res.getString(1) + "---" + res.getNString(2) + "---" + res.getString(3) + "---"
//						+ res.getNString(4) + "---" + res.getString(4) + "---" + res.getNString(5) + "---"
//						+ res.getString(6));
//			}

			st.execute(Query1);

			System.out.println("Table is created");

			con.close();

		} catch (Exception e) {
			System.out.println("DB Connection Failed");
		}
	}

}
