package easy;
import java.util.Scanner;

public class Quadrant {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x and y: ");
        int x = sc.nextInt();
        int y = sc.nextInt();

        if (x > 0 && y > 0) {
            System.out.println("First Quadrant");
        }
        else if (x < 0 && y > 0) {
            System.out.println("Second Quadrant");
        }
        else if (x < 0 && y < 0) {
            System.out.println("Third Quadrant");
        }
        else if (x > 0 && y < 0) {
            System.out.println("Fourth Quadrant");
        }
        else {
            System.out.println("Point lies on Axis or Origin");
        }

        sc.close();
    }
}
