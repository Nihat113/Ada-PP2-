package FinalPrep.Collection;

import java.util.ArrayList;

public class newShoppingList {
    
    public static void main(String[] args) {
        ArrayList<String> newShoppingList = new ArrayList<>();
        newShoppingList.add("coffee");
        newShoppingList.add("tea");
        newShoppingList.add("butter");
        newShoppingList.add("eggs");
        newShoppingList.add("bread");
        newShoppingList.add("kolbasa");
        
        System.out.println(newShoppingList.toString());

        checker(newShoppingList);
        System.out.println(newShoppingList);
    }

    public static void checker(ArrayList<String> newShoppingList) {

        for (int i = 0; i < newShoppingList.size(); i++) {

            if (newShoppingList.get(i).equals("tea")) {
                newShoppingList.remove(i);
                System.out.println("Tea was found and removed!");
                break;
            }
        }
    }
}
