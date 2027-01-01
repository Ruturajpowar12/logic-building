package easy;

import java.util.Scanner;

public class Print1toN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println("Numbers : ");
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }

        System.out.println("\nReverse Numbers : ");
        while (n > 0) {
            System.out.print(n + " ");
            n--;
        }

        sc.close();
    }
}
