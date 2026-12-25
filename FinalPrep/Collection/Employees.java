package FinalPrep.Collection;

import java.util.ArrayList;
import java.util.Iterator;

public class Employees {

    public static int countEmployess(ArrayList<String> employees, String name){
        int count = 0;
        for (String employee : employees) {
            if (employee.equals(name)) {
                count++;
            }
        }
        return count;
    }

    public static void removeEmployee(ArrayList<String> employees, String name) {

        Iterator<String> iterator = employees.iterator();

        while (iterator.hasNext()) {
            String employee = iterator.next();

            if (employee.equals(name)) {
                iterator.remove();
            }
        }
    }
    
    public static void main(String[] args) {
        ArrayList<String> employees = new ArrayList<>();
        employees.add("Ali");
        employees.add("Sara");
        employees.add("John");
        employees.add("Nina");
        employees.add("Ali");
        employees.add("David");

        System.out.println(employees.size());
        System.out.println(employees.contains("Sara"));
        System.out.println(countEmployess(employees, "Ali"));
    }
}
