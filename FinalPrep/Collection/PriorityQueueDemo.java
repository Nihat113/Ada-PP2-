package FinalPrep.Collection;

import java.util.PriorityQueue;

public class PriorityQueueDemo {

    public static void main(String[] args) {

        PriorityQueue<Integer> queue = new PriorityQueue<>();

        queue.add(3); // Ali
        queue.add(2); // Sara
        queue.add(4); // John
        queue.add(1); // Nihat
        queue.add(2); // Turkan

        int bread = 7;
        int count = 0;

        while (!queue.isEmpty()) {

            int required = queue.poll();

            if (required <= bread) {
                bread -= required;
                count++;
            } else {
                break;
            }
        }

        System.out.println("Maximum people served: " + count);
        System.out.println("Remaining bread: " + bread);
    }
}