package easy;

import java.util.Scanner;

public class EvenOrOdd {

	public static void main(String[] args) {
		   
//		int a = 23;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a Number : ");
		int a = sc.nextInt();
		
		if(a% 2 == 0) {
			 System.out.println(a+" is even");
		}else {
			System.out.println(a+" is odd");
		}

	}

}
