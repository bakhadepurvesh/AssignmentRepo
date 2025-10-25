package Stream_Api;

import java.util.Arrays;
import java.util.List;

public class Qb_13 {

	public static void main(String[]args){
		
//From numbers(provided at top of doc),skip the first 5 elements and store rest in list.	
		
	List<Integer>numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);	 
		 
	 List<Integer> a = numbers.stream().skip(5).toList();
		
		 System.out.println(a);
	}
}
