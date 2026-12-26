package easy;

import java.util.Scanner;

public class GradefromMarks {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a mark : ");
		int m = sc.nextInt();
		
		if(m <= 100 && m>= 90) {
			System.out.println("A");
		}else if(m <= 90 && m>= 80) {
			System.out.println("B");
		}else if(m <=80  && m>= 70) {
			System.out.println("C");
		}else if(m <=70  && m>= 60) {
			System.out.println("Pass");
		}else {
			System.out.println("Fail");
		}

	}

}
