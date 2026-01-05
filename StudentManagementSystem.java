package jdbc.miniproject;

import java.util.Scanner;

public class StudentManagementSystem {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		while (true) {

			System.out.println("\n===== Student Management System =====");
			System.out.println("1: View all students");
			System.out.println("2: Insert student");
			System.out.println("3: Delete student");
			System.out.println("4: Update student");
			System.out.println("5: Fetch by ID");
			System.out.println("6: Exit");
			System.out.print("Enter your choice: ");

			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				new ViewAllStudents().view();
				break;

			case 2:
				new AddStudent().add();
				break;

			case 3:
				new DeleteStudent().delete();
				break;

			case 4:
				new UpdateStudent().update();
				break;

			case 5:
				new FetchStudentById().fetch();
				break;

			case 6:
				System.out.println("Thank you! Exiting program...");
				sc.close();
				System.exit(0);

			default:
				System.out.println("Invalid choice! Try again.");
			}
		}
	}
}
