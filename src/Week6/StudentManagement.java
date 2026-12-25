package Week6;
import java.util.ArrayList;
public class StudentManagement {
	static ArrayList<String> students = new ArrayList<>();
	public static void main(String[] args) {
		
		System.out.println("Welcome to Student management system");
		System.out.println("-----------------------------------------------------------");
		
		addStudent("Riman");
		addStudent("Anil");
		addStudent("Nihit");
		addStudent("Prabin");

		displayInfo();
		
	}
	public static void addStudent(String name) {
		students.add(name);
		System.out.println(name+" added successfully. ");
	}
	public static void displayInfo() {
		System.out.println("Student List:");
		for(String student:students){
			System.out.println(students);
		}
	}
}
