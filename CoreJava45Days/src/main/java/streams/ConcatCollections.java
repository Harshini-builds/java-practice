package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Set;
import java.util.stream.Stream;

public class ConcatCollections {

	public static void main(String[] args) {
	String []fruits= {"Apple","Grapes","Kiwi","Guava","Mango","Avacado","PineApple"};
	Set<String> favouritefruits=Set.of("Guava","Kiwi","PineApple","Mango");
	 Arrays.stream(fruits).
	 filter(str->favouritefruits.stream().anyMatch(fruit->fruit.equalsIgnoreCase(str)))
	 .sorted(Comparator.reverseOrder())
	 .forEach(System.out::println);
	}

}
