import java.util.Stack;

public class SortStackUsingRecursion {

    // Sorts the stack in ascending order from bottom to top.
    // The largest element will be at the top.
    public static void sortStack(Stack<Integer> stack) {
        if (stack.isEmpty()) {
            return;
        }

        int value = stack.pop();
        sortStack(stack);
        insertInSortedOrder(stack, value);
    }

    private static void insertInSortedOrder(Stack<Integer> stack, int value) {
        if (stack.isEmpty() || stack.peek() <= value) {
            stack.push(value);
            return;
        }

        int top = stack.pop();
        insertInSortedOrder(stack, value);
        stack.push(top);
    }

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(30);
        stack.push(10);
        stack.push(40);
        stack.push(20);

        sortStack(stack);
        System.out.println("Sorted stack (bottom to top): " + stack);
    }
}

/*
Logic:
- Pop the top element.
- Recursively sort the remaining stack.
- Insert the popped element into its correct sorted position.

Time complexity: O(n^2)
Auxiliary space: O(n) recursion depth
*/
