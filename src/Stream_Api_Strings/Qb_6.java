package Stream_Api_Strings;

import java.util.Arrays;
import java.util.List;
//Remove duplicates from the list
public class Qb_6 { 

	public static void main(String[] args) {
	
	List<String> words = Arrays.asList("apple", "banana", "mango", "orange", 
				                        "grape", "kiwi","melon", "apple", "mango");
	    List<String>list= words.stream().distinct().toList();
		   System.out.println(list);
	}
}
