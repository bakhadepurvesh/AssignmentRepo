package Stream_Api;

import java.util.Arrays;
import java.util.List;

public class Qb_14 {

	public static void main(String[] args) {
		
// From numbers(provided at top of doc),check if all numbers are positive. [o/p - true/false]
		
	List<Integer> numbers = Arrays.asList(1,2,-3,4,5,-6,7,8,9,10);	
		
	  boolean bol =numbers.stream().allMatch(a ->a > 0);
	      System.out.println(bol);   
	}
}
