package Stream_Api_Strings;

import java.util.Arrays;
import java.util.List;

public class Qb_1 {
//	Print all words
	public static void main(String[] args) {
	
   List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi",
				"melon", "apple", "mango");
		
	     words.stream().forEach(a ->System.out.println(a) );	
	}
	
}
