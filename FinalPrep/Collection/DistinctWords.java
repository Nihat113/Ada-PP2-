package FinalPrep.Collection;

import java.util.LinkedHashSet;
import java.util.TreeSet;

public class DistinctWords {
    
    public static void main(String[] args) {
        String[] names = {
            "John", "Anna", "David", "Anna",
            "John", "Sara", "David", "Mike"
        };

        System.out.println(names.toString());


        LinkedHashSet<String> distinctNames = new LinkedHashSet<>();
        for (String name : names) {
            distinctNames.add(name);
        }
        System.out.println(distinctNames);

        
        TreeSet<String> sortedNames = new TreeSet<>();
        for (String name : names) {
            sortedNames.add(name);
        }
        System.out.println(sortedNames);
    }
}
