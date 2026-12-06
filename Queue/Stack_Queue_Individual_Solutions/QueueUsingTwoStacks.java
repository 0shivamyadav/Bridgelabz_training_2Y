import java.util.NoSuchElementException;
import java.util.Stack;

public class QueueUsingTwoStacks {
    static class MyQueue {
        private Stack<Integer> input = new Stack<>();
        private Stack<Integer> output = new Stack<>();

        public void enqueue(int value) {
            input.push(value);
        }

        public int dequeue() {
            moveIfNeeded();
            if (output.isEmpty()) {
                throw new NoSuchElementException("Queue is empty");
            }
            return output.pop();
        }

        public int peek() {
            moveIfNeeded();
            if (output.isEmpty()) {
                throw new NoSuchElementException("Queue is empty");
            }
            return output.peek();
        }

        private void moveIfNeeded() {
            if (output.isEmpty()) {
                while (!input.isEmpty()) {
                    output.push(input.pop());
                }
            }
        }

        public boolean isEmpty() {
            return input.isEmpty() && output.isEmpty();
        }
    }

    public static void main(String[] args) {
        MyQueue queue = new MyQueue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Front: " + queue.peek());
    }
}

/*
Logic:
- Enqueue pushes into the input stack.
- For dequeue, if output is empty, move all input elements to output.
- Pop from output to get FIFO (first-in, first-out) order.

Time complexity:
- Enqueue: O(1)
- Dequeue: O(1) amortized; O(n) when transferring elements
- Space: O(n)
*/
