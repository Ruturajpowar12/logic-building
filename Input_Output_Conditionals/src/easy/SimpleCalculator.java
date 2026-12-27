
package easy;

import java.util.Scanner;

public class SimpleCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Arithmetic Operations");
        
        System.out.print("Enter num1:");
        int num1 = sc.nextInt();

        System.out.print("\nEnter operator (+, -, *, /):");
        char op = sc.next().charAt(0);

        System.out.print("\nEnter num2:");
        int num2 = sc.nextInt();

        

        switch (op) {

            case '+':
                System.out.println("Addition = " + (num1 + num2));
                break;

            case '-':
                System.out.println("Subtraction = " + (num1 - num2));
                break;

            case '*':
                System.out.println("Multiplication = " + (num1 * num2));
                break;

            case '/':
                if (num2 != 0) {
                    System.out.println("Division = " + (num1 / num2));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            default:
                System.out.println("Invalid Operator");
        }

        sc.close();
    }
}
