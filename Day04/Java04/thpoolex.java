package Day04.Java04;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class thpoolex {

    public static void main(String[] args) {

        // Create a thread pool with 3 threads
        ExecutorService exec = Executors.newFixedThreadPool(3);

        // Submit 5 tasks
        for (int i = 1; i <= 5; i++) {

            int taskNo = i; // Required because lambda uses effectively final variables

            exec.execute(() -> {

                System.out.println(
                        "Task " + taskNo +
                        " is running on " +
                        Thread.currentThread().getName());

                try {
                    // Simulate some work
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                System.out.println(
                        "Task " + taskNo +
                        " completed by " +
                        Thread.currentThread().getName());
            });
        }

        // Stop accepting new tasks
        exec.shutdown();
    }
}