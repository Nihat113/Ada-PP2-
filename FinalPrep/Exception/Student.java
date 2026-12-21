package FinalPrep.Exception;


public class Student {
    private String name;
    private String surname;
    private int id;

    public Student(String name, String surname, int id){
        this.name = name;
        this.surname = surname;
        this.id = id;
    }

    public String getName(){
        return name;
    }
    public String getSur(){
        return surname;
    }
    public int getId(){
        return id;
    }

    public void setName(String name) throws IllegalStudentException{
        if (name.length() < 2) {
            throw new IllegalStudentException("Please enter more than 2 char");
        }
        this.name = name;
    }
    public void setSur(String surname) throws IllegalStudentException{
        if (surname.length() < 2) {
            throw new IllegalStudentException("Please enter more than 2 char");
        }
        this.surname = surname;
    }
    public void setId(int id){
        this.id = id;
    }

    static class IllegalStudentException extends Exception{
        public IllegalStudentException(String message){
            super(message);

        }
    }

    public static void main(String[] args) {
        try {
            Student s1 = new Student("Nihat", "Shukurov", 20474);
            s1.setName("N");
            
        } catch (IllegalStudentException e) {
            System.out.println(e.getMessage());

        }
    }
}

