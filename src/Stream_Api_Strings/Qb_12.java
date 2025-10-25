package Stream_Api_Strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Qb_12 {
//	Find the shortest word
	public static void main(String[] args) {
		
		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", 
                "grape", "kiwi","melon", "apple", "mango");
		
		String sh=words.stream().min(Comparator.comparing(a ->a.length())).get();
		 System.out.println(sh);
		
	}
	
}
