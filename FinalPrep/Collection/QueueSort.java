package FinalPrep.Collection;

import java.util.LinkedList;
import java.util.Queue;

public class QueueSort {
    
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();

        queue.add(3); // Ali
        queue.add(2); // Sara
        queue.add(4); // John
        queue.add(1); // Nihat
        queue.add(2); // Turkan
        
        int bread = 7;
        int count = 0;

        while (!queue.isEmpty()) {
            int required = queue.peek();

            if (required <= bread) {
                bread -= queue.poll();
                count++;
            }
            else{
                break;
                }

            

            
        }

    }
}
