package Stream_Api_Strings;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
public class Qb_3 {
//	 Print all words with length greater than 5
	
	public static void main(String[] args) {
		
    List<String> words = Arrays.asList("apple", "banana", "mango", "orange",
    		                            "grape", "kiwi","melon", "apple", "mango");
		
      List<String> la =words.stream().filter(letter -> letter.length()>5).collect(Collectors.toList());
		  
         System.out.println(la);
      
	}
	
}
