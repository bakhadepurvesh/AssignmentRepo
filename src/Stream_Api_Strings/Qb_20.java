package Stream_Api_Strings;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Qb_20 {
//	Skip the first 3 elements and print the rest
	
	public static void main(String[] args) {
	
	List<String> words = Arrays.asList("apple", "banana", "mango", "orange", 
										"grape", "kiwi","melon", "apple", "mango");

	    List<String>d =words.stream().skip(3).collect(Collectors.toList()); 
	           System.out.println(d);
		
	}	
}
