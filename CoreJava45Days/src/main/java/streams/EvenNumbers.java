package streams;

import java.util.Arrays;

public class EvenNumbers {

	public static void main(String[] args) {
	int []array= {5,12,14,18,20,12,24,26,28,30};
	String []s=Arrays.stream(array).
			distinct().
			filter(n->n%2==0&& n>10).
			mapToObj(n->String.valueOf(n)).
			skip(2).
			limit(3).
			toArray(String[]::new);
System.out.println(Arrays.toString(s));
	}

}
