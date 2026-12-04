package streams;

import java.util.Arrays;
import java.util.List;

public class stringOperations {

	public static void main(String[] args) {
	List<String> cities=Arrays.asList("Surat","Shillog","Srinagar","Secendrabad","Surat","Salem");
	cities.stream().
	filter(s->s.startsWith("S")).
	distinct().
	map(s->s.toUpperCase()).
	skip(1).
	forEach(System.out::println);
	

	}

}
