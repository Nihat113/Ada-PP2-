package FinalPrep.Collection;

import java.util.LinkedHashSet;
import java.util.TreeSet;

public class Sorted3 {
    
    public static void main(String[] args) {
        String[] names = {
            "Ali", "Nihat", "Sara", "Ali", "Turkan",
            "Nihat", "John", "Sara"
        };

        LinkedHashSet<String> namesSet = new LinkedHashSet<>();
        for(String name : names){
            namesSet.add(name);
        }
        System.out.println(namesSet);

        TreeSet<String> namesTree = new TreeSet<>();
        for(String name : names){
            namesTree.add(name);
        }
        System.out.println(namesTree);
        
    }
}
