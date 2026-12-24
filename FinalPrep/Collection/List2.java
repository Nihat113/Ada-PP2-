package FinalPrep.Collection;

import java.util.ArrayList;

public class List2 {
    
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("coffee");
        fruits.add("tea");
        fruits.add("breads");
        fruits.add("butter");
        fruits.add("eggs");

        System.out.println(fruits.toString());
        fruits.remove("breads");
        printWithIterator(fruits);
        fruits.remove(2);
        
    }

    public static void printWithIterator(ArrayList<String> fruits){
        for(String fruit : fruits){
            System.out.println(fruit);
        }
    }
}

