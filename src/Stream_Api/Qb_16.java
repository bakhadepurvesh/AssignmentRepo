package Stream_Api;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Qb_16 {

	public static void main(String[] args) {
	
// From numbers(provided at top of doc),convert List<Integer> to List<String>
		
	List<Integer> la = Arrays.asList(1,2,3,4,5,6,7,8,9,10);	
		List<String>l =la.stream().map(a ->String.valueOf(a)).toList();
	         
		 String f = l.stream()
                 .map(s -> "\"" + s+ "\"")   // Add quotes"
                 .collect(Collectors.joining(",","{","}"));
                 System.out.println(f);
		
		
	}
}
