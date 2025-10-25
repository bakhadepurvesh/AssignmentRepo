package Basic_Collection_String;

import java.util.Arrays;
import java.util.Set;
import java.util.HashSet;

public class Qb_11 {
//	Add 10 integers to a Set<Integer> (include some duplicates). Print the set to
//	observe how duplicates are handled
	
	public static void main(String[] args) {
		
              Set<Integer> list = new HashSet<>();
              list.add(90);
              list.add(100);
              list.add(200);
              list.add(90);
              list.add(40);
               System.out.println(list);
	         // Hashset not maintained the insertion order
             // Set is interface or HashSet is a class in java
               
	}	
}
