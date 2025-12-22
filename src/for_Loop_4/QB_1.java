package for_Loop_4;

import java.util.Scanner;
//Write a program to print all natural numbers from 1 to n (n is a user input).
public class QB_1 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter n :");
	int n = sc.nextInt();
	
	for(int a=1;a<n;a++){
		System.out.println(a);
	}
	
}
}
