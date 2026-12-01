package collections;

import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeSet;
public class StudentManagementSystem {
	Scanner scan=new Scanner(System.in);
	TreeSet<Student>set=new TreeSet<>( Comparator.comparingInt(Student::getS_marks)
			.thenComparingInt(Student::getS_id));
	public String addStudent() {
		System.out.println("Enter student id ");
		int s_id=scan.nextInt();
		for(Student student:set) {
			if(s_id==student.getS_id()) {
				return "Student details already exists";
			}
		}
		scan.nextLine();
		System.out.println("Enter Student name");
		String s_name=scan.nextLine();
		System.out.println("Enter student marks");
		int s_marks=scan.nextInt();
		set.add(new Student(s_id,s_name,s_marks));
		return "Student details added ";
	}
	public void displayAllStudents() {
		if(!(set.isEmpty())) {
			for(Student student :set) {
				System.out.println(student);
			}
		}
		else {
			System.out.println("Student data not yet added ");
		}
	}
	public String searchStudentById() {
		System.out.println("Enter student id ");
		int s_id=scan.nextInt();
		for(Student student:set) {
			if(s_id==student.getS_id()) {
				System.out.println(student);
				return "Student Details found";
			}
		}
		return "Student Not found";
	}
	public void highestScore() {
		if(!(set.isEmpty())) {
			System.out.println( set.last());
		}
		else {
			System.out.println("Student data not yet added ");
		}

	}
	public void marksList() {
		if(!(set.isEmpty())) {
			System.out.println(set.descendingSet());
		}
		else {
			System.out.println("Student data not yet added ");
		}
	}
	public int studentCount() {

		return set.size();

	}
	public static void main(String[] args) {
		StudentManagementSystem s=new StudentManagementSystem();
		System.out.println("---------------------------------------------------------------------");
		System.out.println("Student Management Portal");
		System.out.println("---------------------------------------------------------------------");


		while(true) {
			System.out.println("1.Add Student\n2.Display All Students\n3.Search Student\n4.Highest-scoring student "
					+ "\n5.Marks list\n6.Count Of Students\n7.Exit");
			System.out.println("Enter your choice ");
			int choice=s.scan.nextInt();
			switch(choice) {
			case 1:
				System.out.println(s.addStudent());
				break;
			case 2:
				s.displayAllStudents();
				break;
			case 3:
				System.out.println(s.searchStudentById());
				break;
			case 4:
				s.highestScore();
				break;
			case 5:
				s.marksList();
				break;
			case 6:
				System.out.println(s.studentCount());
				break;
			case 7:
				System.out.println("Thanks for visiting our students portal ");
				System.exit(0);
				break;
			default:
				System.out.println("You entered wrong choice check and re-enter it ");
			}
		}
	}

}
