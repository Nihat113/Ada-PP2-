package FinalPrep.Exception;


import java.util.Scanner;

public class Factorial {

    public static int factorial(int n) {

        if (n < 0) {
            throw new IllegalArgumentException(
                "Number cannot be negative!"
            );
        }

        int result = 1;

        for (int i = 1; i <= n; i++) {
            result = result * i;
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        try {

            System.out.println("Factorial: " + factorial(number));

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());

        }

        sc.close();
    }
}