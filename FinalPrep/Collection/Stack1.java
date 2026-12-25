package FinalPrep.Collection;

import java.util.LinkedList;

public class Stack1 {

    public static int printMax(LinkedList<Integer> stack){
        int max = 0;

        for(int number : stack){
            if (max < number) {
                max = number;
            }
        }
        
        return max;
    }
    
    public static void main(String[] args) {
        LinkedList<Integer> stack = new LinkedList<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        stack.push(60);

        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(printMax(stack));
    }
}
