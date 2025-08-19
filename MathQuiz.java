// Abdul Haq Haaziq bin Haji Mohd Taha (24FTT2804)    G.C: DCNG04

import java.util.Scanner;

public class MathQuiz {
    public static void main(String[] args) {
        double random1 = Math.random() * 100;
        double random2 = Math.random() * 100;
        int number1 = (int)random1;
        int number2 = (int)random2;
        int sum = number1 + number2;
        int mod = number1 % number2;
        
        System.out.println("What is " + number1 + " + " + number2 + " ?");
        Scanner input = new Scanner(System.in);
        int answer1 = input.nextInt();
        Boolean tof1 = sum == answer1;
        System.out.println(number1 + " + " + number2 + " = " + answer1 + " is " + tof1);
        
        System.out.println("\nWhat is " + number1 + " % " + number2 + " ?");
        int answer2 = input.nextInt();
        Boolean tof2 = mod == answer2;
        System.out.println(number1 + " % " + number2 + " = " + answer2 + " is " + tof2);
    }
}
