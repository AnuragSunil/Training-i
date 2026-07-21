package Day04.Java04;

class Task extends Thread {

    private String task;

    Task(String task) {
        this.task = task;
    }

    @Override
    public void run() {

        // Print the task and the thread executing it
        System.out.println(task + " is being executed by " +
                Thread.currentThread().getName());

        // Simulate some work
        for (int i = 1; i <= 5; i++) {

            System.out.println(task + " : Step " + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println(task + " Completed!\n");
    }
}

class Counter {

    private int count = 0;

    // synchronized prevents race conditions
    public synchronized void inc() {
        count++;
    }

    public int ret() {
        return count;
    }
}

public class first {

    public static void main(String[] args) throws InterruptedException {

        Counter c = new Counter();

        // Thread by extending Thread
        Thread th1 = new Task("Learn Java");

        // Another Thread
        Thread th2 = new Task("Learn Spring Boot");

        // Lambda Thread
        Thread th3 = new Thread(() -> {

            for (int i = 0; i < 1000; i++) {
                c.inc();
            }

            System.out.println("Lambda Thread Finished");
        });

        // Another Lambda Thread
        Thread th4 = new Thread(() -> {

            for (int i = 0; i < 1000; i++) {
                c.inc();
            }

            System.out.println("Second Lambda Finished");
        });

        // Start all threads
        th1.start();
        th2.start();
        th3.start();
        th4.start();

        // Wait for every thread to finish
        th1.join();
        th2.join();
        th3.join();
        th4.join();

        // Final counter value
        System.out.println("\nFinal Counter = " + c.ret());
    }
}