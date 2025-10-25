package Stream_Api_Strings;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Qb_4 {

	public static void main(String[] args) {
		
// Convert all strings to uppercase and store it in list	

		
     List<String> words = Arrays.asList("apple", "banana", "mango", "orange", 
    		 							"grape", "kiwi","melon", "apple", "mango");

         List<String>la =words.stream().map(word -> word.toUpperCase()).collect(Collectors.toList());
		   System.out.println(la);
         
	}	
}
