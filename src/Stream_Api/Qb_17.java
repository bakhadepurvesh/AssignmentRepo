package Stream_Api;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Qb_17 {

	public static void main(String[] args) {
		
//		From numbers(provided at top of doc),group numbers into even and odd using
//		Collectors.groupingBy()
		// Expected output: {false=[1, 3, 5, 7, 9], true=[2, 4, 6, 8, 10]}
		
		
		List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		
       Map<Boolean,List<Integer>> la=list.stream().collect(Collectors.groupingBy(n -> n%2==0));
		
          System.out.println(la);
		
		
		

	}
}
