package Basic_Collection_String;

import java.util.Set;
import java.util.HashSet;

public class Qb_13 {
//	Create a Set<Integer> and count how many numbers are even
	public static void main(String[] args) {
		 
		 int count =0;
		 
		Set<Integer> stlist = new HashSet<>();
		 stlist.add(2);
		 stlist.add(3);
		 stlist.add(4);
		 stlist.add(5);
		 stlist.add(6);
		 stlist.add(7);
		 stlist.add(8);
		 stlist.add(9);
		 stlist.add(10);
		 
		 
		  for(int a:stlist) {
			  
			  if(a%2==0){
				 count++; 
			  }	  
		  }
		 System.out.println("numbers evenn is: "+count);
	}
}
