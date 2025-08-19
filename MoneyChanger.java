// Abdul Haq Haaziq bin Haji Mohd Taha (24FTT2804)    G.C: DCNG04

import java.util.Scanner;

public class MoneyChanger {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 1 to convert bnd to rm and 2 vise versa: ");
        int choice = input.nextInt();
        System.out.print("Enter the amount to be converted: $");
        double amount = input.nextDouble();
        double convert = choice == 1? (amount*3):(amount/3);
        System.out.printf("The change is $%.2f", convert);
    }
}
