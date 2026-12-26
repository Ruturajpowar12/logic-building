package easy;

import java.util.Scanner;

public class LeapYearCheck {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a year : ");
		int y = sc.nextInt();
		
		if(y % 4 == 0) {
			System.out.println(y+" is Leap Year.");
		}else {
			System.out.println(y+" is not Leap year.");
		}
		

	}

}
