package FinalPrep.Inheritance;

public class Person {

    private String firstName;
    private String lastName;
    private String gender;

    // Constructor
    public Person(String firstName, String lastName, String gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
    }

    // Getters
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getGender() {
        return gender;
    }

    // Setters
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    // toString
    @Override
    public String toString() {
        return "Person{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", gender='" + gender + '\'' +
                '}';
    }

    // equals
    public boolean equals(Person p) {
        return this.firstName.equals(p.firstName)
                && this.lastName.equals(p.lastName)
                && this.gender.equals(p.gender);
    }
}


// TEACHER CLASS
class Teacher extends Person {

    private String faculty;
    private String department;

    // Constructor
    public Teacher(String firstName, String lastName, String gender,
                   String faculty, String department) {

        super(firstName, lastName, gender);

        this.faculty = faculty;
        this.department = department;
    }

    // Getters
    public String getFaculty() {
        return faculty;
    }

    public String getDepartment() {
        return department;
    }

    // Setters
    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    // toString
    @Override
    public String toString() {
        return super.toString() +
                ", faculty='" + faculty + '\'' +
                ", department='" + department + '\'';
    }
}

class Student extends Person{
    private int studentId;

    public Student(int studentId, String firstName, String lastName, String gender){
        super(firstName, lastName, gender);
        this.studentId = studentId;
    }

    public int GetId(){
        return studentId;
    }
    public void SetId(int studentId){
        this.studentId = studentId;
    }

    @Override
    public String toString(){
        return super.toString() + ", studentId=" + studentId;
    }

    public boolean equals(Student s){
        return super.equals(s) && this.studentId == s.studentId;
    }
}