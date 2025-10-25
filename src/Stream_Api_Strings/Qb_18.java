package Stream_Api_Strings;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Qb_18 {
//	 Map each word to its length and collect the result as a list
	public static void main(String[] args) {
	
	List<String> words = Arrays.asList("apple", "banana", "mango", "orange", 
										"grape", "kiwi","melon", "apple", "mango");	
	
	  List<Integer> la= words.stream().map(a ->a.length()).collect(Collectors.toList());
	          System.out.println(la);
	}
}
