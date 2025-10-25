package Stream_Api_Strings;

// Print all words that start with 'a'.
// Expected output: apple, apple

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Qb_2 {
	
	public static void main(String[] args) {
	
	List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi",
	"melon", "apple", "mango");
	
	 List<String> nam =words.stream().filter(a -> a.startsWith("a")).collect(Collectors.toList());
	  
	   System.out.println(nam);
	    
	}	
}
