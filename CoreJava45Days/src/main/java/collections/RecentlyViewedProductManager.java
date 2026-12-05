package collections;
import java.util.Scanner;
import java.util.ArrayDeque;
import java.util.Iterator;
public class RecentlyViewedProductManager {
Scanner scan=new Scanner(System.in);
ArrayDeque<String>queue=new ArrayDeque<>();

public String addProduct() {
	System.out.println("Enter the product name");
	String productname=scan.nextLine().toUpperCase();
	if(!(queue.contains(productname))) {
	queue.addLast(productname);
	return "Product Added Successfully";
	}
	else {
		return "Product Already Exists";
	}
	
}
public void removeProduct() {
	if(!(queue.isEmpty())) {
		queue.pollFirst();
		System.out.println("Successfully Removed");
	}
	else {
	System.out.println("Data not added yet to queue");
	}
}

public void recentlyViewedProduct() {
	if(!(queue.isEmpty())) {
		System.out.println(queue.peekLast());
	}else {
	System.out.println("Data not added yet to queue");
	}
}
public void displayAllProducts() {
	if(!(queue.isEmpty())) {
	Iterator<String>i=queue.iterator();
	while(i.hasNext()) {
		System.out.println(i.next());
	}
	}
	else {
		System.out.println("Data not added yet to queue");
	}
}
public String searchForProduct() {
	if(!(queue.isEmpty())) {
		scan.nextLine();
		System.out.println("Enter the product name");
		String productname=scan.nextLine().toUpperCase();
		if(queue.contains(productname)) {
			return"Product Found "+ productname;
		}	
	}
	return "Product Not found";
}
	public static void main(String[] args) {
		RecentlyViewedProductManager r=new RecentlyViewedProductManager();
		System.out.println("---------------------------------------------------------------------------------");
		System.out.println("E-commerce Application");
		System.out.println("---------------------------------------------------------------------------------");
		while(true) {
		System.out.println("1.Add Product\n2.Remove the oldest viewed product\n3.Recently viewed product"
				+ "\n4.Display viewing history\n5.Search for Product \n6.Exit");
		System.out.println("Enter your choice");
		int choice=r.scan.nextInt();
		r.scan.nextLine();
		switch(choice) {
		case 1:
			System.out.println(r.addProduct());
			break;
		case 2:
			r.removeProduct();
			break;
		case 3:
			r.recentlyViewedProduct();
			break;
		case 4:
			r.displayAllProducts();
			break;
		case 5:
			System.out.println(r.searchForProduct());
			break;
		case 6:
			System.exit(0);
			break;
			default:
				System.out.println("You enter wrong choice check and re-enter");
		}

	}
	}

}
