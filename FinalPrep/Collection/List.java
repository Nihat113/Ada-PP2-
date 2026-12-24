package FinalPrep.Collection;

import java.util.ArrayList;
import java.util.Iterator;

public class List{

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        System.out.println(numbers);
        System.out.println(numbers.toString());

        for (int i = 0; i < numbers.size(); i++) {
            System.out.println(numbers.get(i));
        }

        printWithEnhancedFor(numbers);
        printWithIterator(numbers);

    }

    public static void printWithEnhancedFor(ArrayList<Integer> numbers) {

        for (int number : numbers) {
            System.out.println(number);
        }
    }

    public static void printWithIterator(ArrayList<Integer> numbers) {

        Iterator<Integer> iterator = numbers.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }



}