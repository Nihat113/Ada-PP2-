package FinalPrep.Collection;

import java.util.*;

public class MapDemo {

    public static void iteratorLoop(Map<String, Integer> students) {

        Iterator<Map.Entry<String, Integer>> iterator =
                students.entrySet().iterator();

        while (iterator.hasNext()) {

            Map.Entry<String, Integer> entry = iterator.next();

            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }

    public static void main(String[] args) {

        Map<String, Integer> students = new HashMap<>();

        students.put("Ali", 21);
        students.put("Nihat", 22);
        students.put("Sara", 20);
        students.put("Turkan", 23);
        students.put("John", 25);

        iteratorLoop(students);

        ArrayList<Map.Entry<String, Integer>> list =
        new ArrayList<>(students.entrySet());

        list.sort(Map.Entry.comparingByValue(
                Comparator.reverseOrder()));

        System.out.println(list);
    }
}