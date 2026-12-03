package streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class EvenOdd {

	public static void main(String[] args) {
		int []numbers= {3,6,1,8,5,10,7};
		long count=Arrays.stream(numbers).
				filter(number ->number%2==0).
				map(number -> number*number).
				sorted().
				peek(System.out::println).
				count();
		System.out.println("Count of Even numbers squares are :"+count);
	}

}
