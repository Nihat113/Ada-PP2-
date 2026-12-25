package FinalPrep.Collection;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

public class List4 {

    public static void main(String[] args) {

        String[] students = {
            "Ali", "Sara", "John", "Ali",
            "Leyla", "Sara", "Nina", "John"
        };

        // PART 1: HashSet
        HashSet<String> uniqueStudents = new HashSet<>();

        for (String student : students) {
            uniqueStudents.add(student);
        }

        System.out.println("HashSet:");
        System.out.println(uniqueStudents);

        System.out.println("Unique students: " + uniqueStudents.size());


        // PART 2: LinkedHashSet
        LinkedHashSet<String> orderedStudents = new LinkedHashSet<>();

        for (String student : students) {
            orderedStudents.add(student);
        }

        System.out.println("\nLinkedHashSet:");
        System.out.println(orderedStudents);

        // PART 3: Check if Sara exists
        System.out.println("\nSara exists: " +
                orderedStudents.contains("Sara"));
    }
}

