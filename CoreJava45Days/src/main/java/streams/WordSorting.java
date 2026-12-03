package streams;

import java.util.Arrays;
import java.util.List;

public class WordSorting {

	public static void main(String[] args) {
		String sentence="Our Channel provides Amazing Automation content for java and seleinum learns and professionals";
	     List<String> s=Arrays.asList(sentence.split(" "));
	     s.stream().filter(str->str.startsWith("A")|| str.startsWith("a")).
	     map(str ->new StringBuilder(str).reverse().toString().toLowerCase()).
	     sorted().
	     forEach(str -> System.out.println(str +" "+str.length()));
	    
	}

}
