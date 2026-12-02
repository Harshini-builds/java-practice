package collections;

import java.util.Scanner;
import java.util.Queue;
import java.util.Iterator;
import java.util.LinkedList;
public class CustomerServiceTokenManagement {
Scanner scan=new Scanner(System.in);
Queue<Integer>q=new LinkedList<>();

public String newCustomer() {
	System.out.println("Enter the token number ");
	int token=scan.nextInt();
	if(!(q.contains(token))) {
		q.offer(token);
		return "Token Added";
	}
   return "Token Already exists";
}

public void displayAllCustomer() {
	if(!(q.isEmpty())) {
		Iterator<Integer>i=q.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
	}
	else {
		System.out.println("No token data added yet");
	}
}
public void serveNextCustomer() {
	System.out.println(q.poll());
}
public void displayNextCustomer() {
	System.out.println(q.element());
}
	public static void main(String[] args) {
		CustomerServiceTokenManagement c=new CustomerServiceTokenManagement();
		while(true) {
		System.out.println("1.Add Customer\n2.Display all waiting tokens\n3.Serve next Customer\n4.Display nextCustomer"
	 	+ "\n5.Total waiting customern\6.Exit");
		System.out.println("Enter your choice ");
		int choice=c.scan.nextInt();
		switch(choice) {
		case 1:
			System.out.println(c.newCustomer());
			break;
		case 2:
			c.displayAllCustomer();
			break;
		case 3:
			c.serveNextCustomer();
			break;
		case 4:
			c.displayNextCustomer();
			break;
		case 5:
			System.out.println(c.q.size());
			break;
		case 6:
			System.exit(0);
			break;
			default:
				System.out.println("Check and re-enter the choice");
			
		}

	}
	}

}
