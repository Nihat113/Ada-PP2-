package FinalPrep.String;

public class sortingStrings {
    
    public static String sortString(String text){

        char[] letters = text.toCharArray();
        for (int i = 0; i < letters.length - 1; i++) {

            for (int j = 0; j < letters.length - 1; j++) {

                if (letters[j] > letters[j + 1]) {

                    char temp = letters[j];

                    letters[j] = letters[j + 1];

                    letters[j + 1] = temp;
                }
            }
        }


        return new String(letters);
    }

    public static void main(String[] args) {
        String text = "dcab";

        String result = sortString(text);
        System.out.println(result);
    }
}
