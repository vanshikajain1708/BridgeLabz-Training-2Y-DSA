import java.util.*;

class QueueUsingStacks {
    Stack<Integer> s1 = new Stack<>();
    Stack<Integer> s2 = new Stack<>();

    // Enqueue (Insert)
    void enqueue(int x) {
        s1.push(x);
        System.out.println(x + " inserted");
    }

    // Dequeue (Remove)
    int dequeue() {
        if (s1.isEmpty() && s2.isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }

        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        return s2.pop();
    }

    // Peek (Front element)
    int peek() {
        if (s1.isEmpty() && s2.isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }

        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        return s2.peek();
    }

    // Display queue (for understanding)
    void display() {
        if (s1.isEmpty() && s2.isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        Stack<Integer> temp = new Stack<>();

        // Print s2 (correct order)
        for (int i = s2.size() - 1; i >= 0; i--) {
            System.out.print(s2.get(i) + " ");
        }

        // Print s1 (reverse order)
        for (int i = 0; i < s1.size(); i++) {
            temp.push(s1.get(i));
        }

        while (!temp.isEmpty()) {
            System.out.print(temp.pop() + " ");
        }

        System.out.println();
    }
}

public class QueueTwo{
    public static void main(String[] args) {
        QueueUsingStacks q = new QueueUsingStacks();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println("Queue elements:");
        q.display();

        System.out.println("Dequeued: " + q.dequeue());
        System.out.println("Front element: " + q.peek());

        System.out.println("Queue after operations:");
        q.display();
    }
}