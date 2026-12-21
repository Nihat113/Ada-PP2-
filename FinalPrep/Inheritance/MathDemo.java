package FinalPrep.Inheritance;

public class MathDemo {
    private int a;
    private int b;

    public MathDemo(int a, int b){
        this.a = a;
        this.b = b;
    }

    public int getA(){
        return a;
    }

    public int getB(){
        return b;
    }

    public void setA(int a){
        this.a = a;   
    }

    public void setB(int b){
        this.b = b;
    }

    public static int min(int a, int b){
        int min;
        if (a > b) {
            min = b;
        }
        else{
            min = a;
        }
        return min;

    }    

    public static int max(int a, int b){
        int max;
        if (a < b) {
            max = b;
        }
        else{
            max = a;
        }
        return max;
    }

    public int sum(int[] args){
        int sum;
        sum = a+b;
        return sum;
    }

    public float mean(int[] args){
        float mean;
        mean = (a+b)/2;
        return mean;
    }

    public static void main(String[] args) {
        int a = 5;
        int b = 7;

        System.out.println(max(a, b));

        




    }
}
