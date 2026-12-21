package FinalPrep.Exception;

import java.util.ArrayList;


public class Stack {

    private ArrayList<Integer> elements;

    public Stack() {
        elements = new ArrayList<>();
    }

    public void push(int value) {
        if (elements.isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        elements.add(value);
    }

    public int pop() {
        if (elements.isEmpty()) {
            throw new RuntimeException("Stack is empty!");
        }
        return elements.remove(elements.size() - 1);
    }

    public int peek() {
        return elements.get(elements.size() - 1);
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }

    public int size() {
        return elements.size();
    }

    public static void main(String[] args) {

        try {
            Stack stack = new Stack();

            stack.push(10);
            stack.push(20);
            stack.push(30);

            System.out.println("Top element: " + stack.peek());
            System.out.println("Removed: " + stack.pop());
            System.out.println("Stack size: " + stack.size());

        } catch (RuntimeException e) {
            System.out.println("Stack is empty!");
        }
    }
}
