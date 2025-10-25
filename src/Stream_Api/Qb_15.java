package Stream_Api;

import java.util.Arrays;
import java.util.List;

public class Qb_15 {

	public static void main(String[] args) {
	
// From numbers(provided at top of doc),check if any number is divisible by 7.[o/p - true/false]		
		
	List<Integer>numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);	
		
	boolean b = numbers.stream().anyMatch(a -> a%7==0);
		 System.out.println(b);
	}
}
