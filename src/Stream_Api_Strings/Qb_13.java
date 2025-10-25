package Stream_Api_Strings;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Qb_13 {
//	join all words into a single string separated by commas
	
	public static void main(String[] args) {
	
	List<String> words = Arrays.asList("apple", "banana", "mango", "orange", 
                                        "grape", "kiwi","melon", "apple", "mango");

	   String a = words.stream().collect(Collectors.joining(","));	
	       System.out.println(a);
	}
}
