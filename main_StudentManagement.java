import java.util.ArrayList;
import java.util.Scanner;

//Main class to run the program
public class main_StudentManagement {


	public static void main(String[] args) 
	{
		  Scanner scanner = new Scanner(System.in);
		  //Create a new list to store Student Objects
		  ArrayList<Student> list = new ArrayList<>();

		 System.out.println("=== Student Management ===");
		 try
		 {
			 //Input total number of students
			 System.out.print("How many students do you want to enter? ");
			 int n = Integer.parseInt(scanner.nextLine());

			 //Input every student's attributes
			 for (int i = 0; i < n; i++) 
			 {
				 	System.out.println("\nStudent " + (i + 1));

		             System.out.print("Name: ");
		             String name = scanner.nextLine();

		             System.out.print("Age: ");
		             int age = Integer.parseInt(scanner.nextLine());

		             System.out.print("Grade:");
		             double grade = Double.parseDouble(scanner.nextLine());

		             Student s = new Student(name, age, grade);
		             list.add(s);
		         }

		         // Print every student
		         System.out.println("\n--- Students List ---");
		         for (Student s : list) {
		             s.printInfo();
		         }

		         // Grade sum calculation
		         double sum = 0;
		         for (Student s : list) {
		             sum += s.getGrade();
		         }

		         // Grade average calculation
		         double average = sum / list.size();
		         System.out.println("\nGrade average: " + average);
		 }
		 	catch (NumberFormatException e) {
		         System.out.println("Error: Please enter correct numerical values!");
		     } catch (Exception e) {
		         System.out.println("Generic Error: " + e.getMessage());
		     }

		     scanner.close();
	}

}