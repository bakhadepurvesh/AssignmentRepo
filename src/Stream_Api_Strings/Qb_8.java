package Stream_Api_Strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Qb_8 {
//	Sort the list in reverse alphabetical order
	
	public static void main(String[] args) {
	
    List<String> words = Arrays.asList("apple", "banana", "mango", "orange", 
                                       "grape", "kiwi","melon", "apple", "mango");
		
	 List<String>l = words.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());	
		 System.out.println(l);
		
	}
	
}
