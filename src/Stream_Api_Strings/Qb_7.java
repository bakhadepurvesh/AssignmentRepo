package Stream_Api_Strings;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

//Sort the list alphabetically
public class Qb_7 {
	public static void main(String[] args) {
		
    List<String> words = Arrays.asList("apple", "banana", "mango", "orange", 
					                    "grape", "kiwi","melon", "apple", "mango");
	/// first way
//      List<String>la= words.stream().sorted().collect(Collectors.toList());
//          System.out.println(la);  
        
    ///second way
//       Collections.sort(words);
//         System.out.println(words);     
}
}   