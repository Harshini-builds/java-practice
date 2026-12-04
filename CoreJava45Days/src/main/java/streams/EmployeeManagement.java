package streams;

import java.util.Arrays;
import java.util.List;

public class EmployeeManagement {

	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(
				new Employee("Arjun", 28000),
				new Employee("Meera", 52000),
				new Employee("Rahul", 61000),
				new Employee("Divya", 47000),
				new Employee("Karan", 75000),
				new Employee("Neha", 82000));
		
				employees.stream().map(e->{
				     if(e.getSalary()<=30000) {
					e.setSalary(e.getSalary()*1.15) ;
				     }
				     else if (e.getSalary()>30000&&e.getSalary()<=75000) {
				    e.setSalary(e.getSalary()*1.12);
				     }
				     else if (e.getSalary()>75000) {
				    	e.setSalary(e.getSalary()*1.10);
				     }
				    return e;
			}).
		   filter(e->e.getSalary() >50000)
		   .forEach(e -> System.out.printf("%s- %.2f%n", e.getName(), e.getSalary()));
		}

				
	
}
