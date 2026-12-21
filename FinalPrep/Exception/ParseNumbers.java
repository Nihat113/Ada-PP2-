package FinalPrep.Exception;

import java.util.Scanner;

public class ParseNumbers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter numbers: ");
        String input = sc.nextLine();

        String[] numbers = input.split("\\s+");

        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {

            try {

                int number = Integer.parseInt(numbers[i]);

                sum = sum + number;

            } catch (NumberFormatException e) {

                // Ignore invalid input

            }
        }

        System.out.println("Sum: " + sum);

        sc.close();
    }
}