package Midterm;

import java.util.Scanner;

public class scannerArray {

    public static void displayGrade(int[] student){
        for(int i = 0; i < student.length; i++){
            System.out.print("Student " + (i+1) + " grade is " + student[i]);
        }
    }

    public static void totalGrades(int[] student){
        int sum = 0;
        for(int i = 0; i < student.length; i++){
            sum = sum + student[i];
        }
        System.out.println("Total grades: " + sum);
    }

    public static void totalAverage(int[] student){
        int sum = 0;
        for(int i = 0; i < student.length; i++){
            sum = sum + student[i];
        }
        int ave = sum / student.length;
        System.out.println("Total grades: " + ave);
    }


    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Please enter number of students: ");
        int numberStudent = input.nextInt();

        int[] student = new int[numberStudent];

        for(int i = 0; i < student.length; i++){
            System.out.print("Enter the student " + (i+1) + " grade");
            int grade = input.nextInt();
            student[i] = grade;  
        }
        input.close();

        displayGrade(student);
        totalGrades(student);
        totalAverage(student);   
    }
}
