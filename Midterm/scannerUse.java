package Midterm;
import java.util.Scanner;

public class scannerUse {
    
    public static void main(String[] args) {
        Scanner st = new Scanner(System.in);

        System.out.print("Name of Student: ");
        String name = st.next();

        System.out.print("Age of Student: ");
        int age = st.nextInt();

        System.out.print("GPA of Student: ");
        double gpa = st.nextDouble();

        System.out.print("ID of Student: ");
        int id = st.nextInt();

        st.close();

        System.out.println("\n===== STUDENT INFORMATION =====");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
        System.out.println("ID: " + id);

    }
}
