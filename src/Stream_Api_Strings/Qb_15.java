package Stream_Api_Strings;

import java.util.Arrays;
import java.util.List;

public class Qb_15 {
//	Check if all words have more than 3 letters
	
	public static void main(String[] args) {
		
	List<String> words = Arrays.asList("apple", "banana", "mango", "orange", 
										"grape", "kiwi","melon", "apple", "mango");
	
	      boolean al= words.stream().allMatch(a -> a.length() > 3);
	      System.out.println(al);
	
	}	
}
