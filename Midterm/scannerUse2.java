package Midterm;

import java.util.Scanner;

public class scannerUse2 {

    public static void main(String[] args) {
        Scanner st = new Scanner(System.in);

        System.out.println("First Name: ");
        String name = st.next();
        

        System.out.println("Last Name: ");
        String lname = st.next();

        System.out.println("University Name: ");
        String uni = st.nextLine();

        System.out.println("Age of Student: ");
        int age = st.nextInt();
        st.close();
    }
    
}
