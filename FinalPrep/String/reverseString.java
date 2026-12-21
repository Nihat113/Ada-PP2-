package FinalPrep.String;

public class reverseString {

    public static String revString(String text) {

        String reversed = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }

        return reversed;
    }

    public static void main(String[] args) {

        String text = "Hello";

        String result = revString(text);

        System.out.println(result);
    }
}