package FinalPrep.Collection;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;

public class AccountOne implements Comparable<Account> {

    private String firstname;
    private String lastname;
    private double balance;

    public AccountOne(String firstname, String lastname, double balance){
        this.firstname = firstname;
        this.lastname = lastname;
        this.balance = balance;
    }

    @Override
    public int compareTo(Account other) {
        return Double.compare(this.balance, other.getBalance());
    }

    public int compareToSt(Account other){
        return this.firstname.compareTo(other.getFirstname());
    }

    public String toString(ArrayList<Account> account){
        return this.firstname + " " + this.lastname + " - " + this.balance;
    }


    public static void main(String[] args) {

        ArrayList<Account> account = new ArrayList<>();

        account.add( new Account("Nihat", "Shukurov", 1500));
        account.add( new Account("Turkan", "Sharifli", 10000));

        Collections.sort(account);

        System.out.println(account.toString());
    }
    
}
