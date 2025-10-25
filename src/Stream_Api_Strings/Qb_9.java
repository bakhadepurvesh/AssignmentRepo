package Stream_Api_Strings;

import java.util.Arrays;
import java.util.List;

 public class Qb_9 {
	
 public static void main(String[] args) {
// Count how many times "apple" appears
	 
 List<String> words = Arrays.asList("apple", "banana", "mango", "orange", 
                                       "grape", "kiwi","melon", "apple", "mango");	
	
   long nu = words.stream().filter(a -> a.equals("apple")).count();
 
	 System.out.println(nu);
}
}
