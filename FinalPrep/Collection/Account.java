package FinalPrep.Collection;

import java.util.ArrayList;

public class Account implements Comparable<Account> {
    private String firstname;
    private String lastname;
    private double balance;

    public Account(String firstname, String lastname, double balance){
        this.firstname = firstname;
        this.lastname = lastname;
        this.balance = balance;
    }

    @Override
    public String toString(){
        return firstname + " " + lastname + " - " + balance;
    }

    @Override
    public int compareTo(Account other){
        String fullname = this.firstname + " " + this.lastname;
        String otherfullname = other.firstname + " " + other.lastname;

        return fullname.compareTo(otherfullname);

    }



    public static void main(String[] args) {
        ArrayList<Account> account = new ArrayList<>();

        account.add(new Account("Nihat", "Shukurov", 50));
        account.add(new Account("Turkan", "Sharifli", 100));

        System.out.println(account);




    }


    
}