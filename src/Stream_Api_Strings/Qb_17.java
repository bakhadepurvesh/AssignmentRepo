package Stream_Api_Strings;

import java.util.Arrays;
import java.util.List;

public class Qb_17 {
//	Filter and collect words that contain the letter 'e'
	
	public static void main(String[] args) {
		
	List<String> words = Arrays.asList("apple", "banana", "mango", "orange", 
										"grape", "kiwi","melon", "apple", "mango");
     
	  List<String>list =words.stream().distinct().filter(a -> a.contains("e")).toList();
	     System.out.println(list);
	
	
		
	}
}
