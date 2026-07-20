package Day03.java03;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

// Stack Class
class StackDemo {

    public void display() {

        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("----- Stack -----");
        System.out.println("Stack      : " + stack);
        System.out.println("Peek       : " + stack.peek());
        System.out.println("Pop        : " + stack.pop());
        System.out.println("After Pop  : " + stack);
        System.out.println("Is Empty   : " + stack.isEmpty());
        System.out.println("Search(10) : " + stack.search(10));
    }
}

// Queue Class
class QueueDemo {

    public void display() {

        Queue<Integer> queue = new LinkedList<>();

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println("\n----- Queue -----");
        System.out.println("Queue       : " + queue);
        System.out.println("Peek        : " + queue.peek());
        System.out.println("Poll        : " + queue.poll());
        System.out.println("After Poll  : " + queue);
        System.out.println("Is Empty    : " + queue.isEmpty());
    }
}

// Main Class
public class ds {

    public static void main(String[] args) {

        StackDemo stackDemo = new StackDemo();
        stackDemo.display();

        QueueDemo queueDemo = new QueueDemo();
        queueDemo.display();
    }
}