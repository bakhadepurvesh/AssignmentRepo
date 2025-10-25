package Stream_Api_Strings;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Qb_19 {
// Get the first 3 elements of the list
	
 public static void main(String[] args) {
	
 List<String> words = Arrays.asList("apple", "banana", "mango", "orange", 
									"grape", "kiwi","melon", "apple", "mango");
	
     List<String> li =words.stream().limit(3).collect(Collectors.toList());
          System.out.println(li);
 
}	

}
