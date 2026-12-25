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
		searchStudent("Gopal");
		deleteStudent("Anil");
		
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
	public static void searchStudent (String string) {
		if(students.contains(string)) {
			System.out.println(string+" found.");
		}
		else {
			System.out.println(string+" not found");
		}
		
	}
	public static void deleteStudent(String name) {
		if(students.remove(name)) {
			System.out.println(name+ "record delete");
			
		}
		else {
			System.out.println(name+ "record not found");
		}
	}
}
