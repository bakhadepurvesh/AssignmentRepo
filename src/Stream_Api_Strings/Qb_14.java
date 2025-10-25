package Stream_Api_Strings;

import java.util.Arrays;
import java.util.List;

public class Qb_14 {
//	Check if any word contains the letter 'z'.
	
	public static void main(String[] args) {
		
	List<String> words = Arrays.asList("apple", "banana", "mango", "orange", 
                                        "grape", "kiwi","melon", "apple", "mango");
	
	
	      boolean a = words.stream().anyMatch(q ->q.contains("z"));
		        System.out.println(a);
	}
}
