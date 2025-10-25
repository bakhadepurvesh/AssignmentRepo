package Stream_Api_Strings;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Qb_16 {
//	Group words by their length using Collectors.groupingBy()
//	 Example output: {4=[kiwi], 5=[grape, mango], 6=[banana, orange], ...}
	public static void main(String[] args) {
		
	List<String> words = Arrays.asList("apple", "banana", "mango", "orange", 
										"grape", "kiwi","melon", "apple", "mango");

   Map<Object,List<String>> ci =words.stream().distinct().collect(Collectors.groupingBy(a -> a.length()));
		 System.out.println(ci);	
	}
}
