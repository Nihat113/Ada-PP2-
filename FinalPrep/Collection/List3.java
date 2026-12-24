package FinalPrep.Collection;

import java.util.ArrayList;
import java.util.Collections;

public class List3 {
    
    public static void main(String[] args) {
        ArrayList<String> newShoppingList = new ArrayList<>();
        newShoppingList.add("coffee");
        newShoppingList.add("tea");
        newShoppingList.add("butter");
        newShoppingList.add("eggs");
        newShoppingList.add("bread");
        newShoppingList.add("kolbasa");

        System.out.println(newShoppingList);
        newShoppingList.remove(0);
        System.out.println(newShoppingList);
        lastRemove(newShoppingList);
        System.out.println(newShoppingList);

        Collections.sort(newShoppingList);
        System.out.println(newShoppingList);

        newShoppingList.sort(null);
        System.out.println(newShoppingList);    
    }

    public static void lastRemove(ArrayList<String> newShoppingList){
        int size = newShoppingList.size();
        newShoppingList.remove(size-1);


    }
}
