package easy;

import java.util.Scanner;

public class SwapTwoNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter Num1: ");
        int n1 = sc.nextInt();

        System.out.print("\nEnter Num2: ");
        int n2 =sc.nextInt();
        
        System.out.println("Original Number are : "+n1+" and "+n2);
        
        n1 = n1 + n2;
        n2 = n1 - n2;
       n1 = n1 - n2;
        System.out.println("Swapped Number are : "+n1+" and "+n2);
	}

}
