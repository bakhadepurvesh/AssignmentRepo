package Stream_Api_Strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Qb_11 {
//	Find the longest word
	public static void main(String[] args) {
		
	List<String> words = Arrays.asList("apple", "banana", "mango", "orange", 
                                       "grape", "kiwi","melon", "apple", "mango");

	   String b = words.stream().max(Comparator.comparing(a -> a.length())).get();
		  System.out.println(b);
	} 
	
}
