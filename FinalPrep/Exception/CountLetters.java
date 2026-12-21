package FinalPrep.Exception;

import java.util.Scanner;

class InvalidWordException extends Exception{
    public InvalidWordException(String message){
        super(message);
    }
}

public class CountLetters {

public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    System.out.print("Enter a word: ");
    String text = input.nextLine();

    int count = 0;

    try {
        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (!Character.isLetter(ch)) {
                throw new InvalidWordException("Invalid character!");
            }

            count++;
        }

        System.out.println("Number of letters: " + count);

    } catch (InvalidWordException e) {
        System.out.println(e.getMessage());
    }

    input.close();
}


}
