package FinalPrep.Exception;

public class Invoice {
    private int quantity;
    private double price;


    public Invoice(int quantity, double price){
        if (quantity < 0 || price < 0) {
        throw new IllegalArgumentException("Quantity and price cannot be negative!");
        }
        this.quantity = quantity;
        this.price = price;
    }

    public double getPrice(){
        return price;
    }
    public int getQuantity(){
        return quantity;
    }
    public void setPrice(double price){
        if (price < 0) {
            throw new IllegalArgumentException("Price can not be negative");
        }
        this.price = price;
    }
    public void setQuantity(int quantity){
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity can not be negative");
        }
        this.quantity = quantity;
    }

        public static void main(String[] args) {
        try {

            Invoice invoice = new Invoice(-2, 1000);

            invoice.setQuantity(-5);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());

        }
    }
}