// Abdul Haq Haaziq bin Haji Mohd Taha (24FTT2804)    G.C: DCNG04

import java.util.Scanner;

public class ReverseOfInteger {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer between 100 and 999: ");
        int integer = input.nextInt();
        int no1 = integer / 100;
        int no2 = integer / 10 % 10;
        int no3 = integer % 10;
        System.out.println("The reverse of " + integer + " is " + no3+no2+no1);
    }
}
