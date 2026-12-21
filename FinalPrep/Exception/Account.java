package FinalPrep.Exception;

public class Account {
    private double balance;
    private String name;


    public Account(double balance, String name){
        this.name = name;
        this.balance = balance;
    }

    public String getName(){
        return name;
    }

    public double getBalance(){
        return balance;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setBalance(double balance){
        this.balance = balance;
    }
    static class InvalidAmountException extends Exception{
        public InvalidAmountException(String message){
        super(message);
    }
    }

    public void withdraw(int amount) throws InvalidAmountException{
        if (balance < amount) {
            throw new InvalidAmountException("Amount can not be more than balance");  
        }
        else{
            balance = balance - amount;
        }
    }



    public static void main(String[] args) {
        try {
            Account c1 = new Account(500, "Nihat");
            c1.withdraw(600);
        } catch (InvalidAmountException e) {
            System.out.println(e.getMessage());
        }
    }
}
