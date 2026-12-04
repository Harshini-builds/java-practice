package streams;

import java.util.Arrays;
import java.util.stream.IntStream;

public class RemovingDuplicateNumbers {

	public static void main(String[] args) {
	int [] arr=IntStream.of(1,8,2,5,3,2,8,5,6,5).
			distinct().
			limit(4).
			toArray();
	System.out.println(Arrays.toString(arr));
	}

}
