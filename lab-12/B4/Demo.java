// Write a Java program that divides two numbers. If Num1 or Num2 were not an integer,
// the program would throw a Number Format Exception. If Num2 were Zero, the program
// would throw an Arithmetic Exception. Display appropriate message for each exception.
// [B]

import java.util.Scanner;

public class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("Enter first number: ");
            String num1 = sc.nextLine();

            System.out.println("Enter second number: ");
            String num2 = sc.nextLine();

            int n1 = Integer.parseInt(num1);
            int n2 = Integer.parseInt(num2);

            int result = n1 / n2;

            System.out.println("Result = " + result);

        } catch (NumberFormatException e) {

            System.out.println("Invalid number format!");

        } catch (ArithmeticException e) {

            System.out.println("Cannot divide by zero!");

        }

        sc.close();
    }
}