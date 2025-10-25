package Stream_Api_Strings;

import java.util.Arrays;
import java.util.List;

public class Qb_5 {
//	Convert all strings to lowercase and store it in list.
	
	public static void main(String[] args) {
		
    List<String> words = Arrays.asList("apple", "banana", "mango", "orange", 
					                    "grape", "kiwi","melon", "apple", "mango");
	
      List<String> l=words.stream().map(word -> word.toLowerCase()).toList();
		System.out.println(l);
		
	}
}
