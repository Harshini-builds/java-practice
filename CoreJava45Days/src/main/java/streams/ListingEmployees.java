package streams;

import java.util.Arrays;
import java.util.List;

public class ListingEmployees {

	public static void main(String[] args) {
		List<String> employees=Arrays.asList("John","Alxender","Ben","David","Christiana","Amy");
		
        employees.stream().
        filter(s ->s.length()>=5).
        map(s ->s.toUpperCase()).
        sorted().
        forEach(System.out::println);
	}

}
