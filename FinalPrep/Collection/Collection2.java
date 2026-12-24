package FinalPrep.Collection;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Collection2 {

    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("text.txt");
        Scanner input = new Scanner(file);
        ArrayList<Task> tasks = new ArrayList<>();

        while (input.hasNextLine()) {
            String line = input.nextLine();
            System.out.println(line);

            String[] parts = line.split(",");

            String name = parts[0];
            int priority = Integer.parseInt(parts[1]);
            int duration = Integer.parseInt(parts[2]);

            Task task = new Task(name, priority, duration);

            tasks.add(task);

        }
        input.close();
    }
}

class Task {
    String name;
    int priority;
    int duration;

    public Task(String name, int priority, int duration) {
        this.name = name;
        this.priority = priority;
        this.duration = duration;
    }
}
