
package easy;

import java.util.Scanner;

public class ProfitLoss {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Cost Price:");
        double cp = sc.nextDouble();

        System.out.println("Enter Selling Price:");
        double sp = sc.nextDouble();

        if (cp <= 0 || sp < 0) {
            System.out.println("Invalid Price");
        }
        else if (sp > cp) {

            double profit = sp - cp;
            double percentage = (profit / cp) * 100;

            System.out.println("Profit = " + profit);
            System.out.println("Profit Percentage = " + percentage + "%");

        }
        else if (cp > sp) {

            double loss = cp - sp;
            double percentage = (loss / cp) * 100;

            System.out.println("Loss = " + loss);
            System.out.println("Loss Percentage = " + percentage + "%");

        }
        else {
            System.out.println("No Profit No Loss");
        }

        sc.close();
    }
}
