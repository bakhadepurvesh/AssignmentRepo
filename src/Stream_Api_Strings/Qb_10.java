package Stream_Api_Strings;

import java.util.Arrays;
import java.util.List;

public class Qb_10 {
//	Count words with length exactly 5
	public static void main(String[] args) {
		
	List<String> words = Arrays.asList("apple", "banana", "mango", "orange", 
                                        "grape", "kiwi","melon", "apple", "mango");
		
	    List<String> l = words.stream().distinct().filter(a ->a.length()==5).toList();
	       
	     System.out.println("words with length exactly :"+l);
	}
	
}
