package FinalPrep.String;

public class explodedString {

    public static String expString(String text){

        StringBuilder result = new StringBuilder();

        for(int i = 0; i < text.length(); i++){
            result.append(text.substring(0, i + 1));
        }
        return result.toString();
    }
    

    public static void main(String[] args) {
        String text = "Baku";
        String result = expString(text);

        System.out.println(result);

    
    }
}
