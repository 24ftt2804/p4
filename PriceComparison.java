// Abdul Haq Haaziq bin Haji Mohd Taha (24FTT2804)    G.C: DCNG04

import java.util.Scanner;

public class PriceComparison {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.print("Enter the price of the 1st package: $");
            double price1 = input.nextDouble();
            System.out.print("Enter the weight of the 1st package in gram: ");
            double weight1 = input.nextDouble();
            System.out.print("\nEnter the price of the 2nd package: $");
            double price2 = input.nextDouble();
            System.out.print("Enter the weight of the 2nd package in gram: ");
            double weight2 = input.nextDouble();

            double worth1 = weight1 / price1;
            double worth2 = weight2 / price2;

            String worth = worth1 > worth2 ? "It is worth more to buy the 1st package":"It is worth more to buy the 2nd package";
            System.out.println("\n" + worth);
        }
}
