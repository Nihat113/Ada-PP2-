package FinalPrep.Collection;

import java.util.LinkedList;
import java.util.Queue;

public class Queue2 {

    public void kassa(Queue<Integer> line, int people){
        int number = line.size();
        number = people + number;

    }
    
    public static void main(String[] args) {
        Queue<Integer> line = new LinkedList<Integer>();
        int people = 5;

        line.size();
        line.add(2);
        line.add(6);
        line.add(4);
        line.add(6);

        new Queue2().kassa(line, people);
    }
}
