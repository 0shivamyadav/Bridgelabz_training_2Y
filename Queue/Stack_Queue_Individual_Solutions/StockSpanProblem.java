import java.util.Arrays;
import java.util.Stack;

public class StockSpanProblem {

    public static int[] calculateStockSpan(int[] prices) {
        int n = prices.length;
        int[] span = new int[n];
        Stack<Integer> stack = new Stack<>(); // Stores indices.

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && prices[stack.peek()] <= prices[i]) {
                stack.pop();
            }

            if (stack.isEmpty()) {
                span[i] = i + 1;
            } else {
                span[i] = i - stack.peek();
            }

            stack.push(i);
        }

        return span;
    }

    public static void main(String[] args) {
        int[] prices = {100, 80, 60, 70, 60, 75, 85};
        int[] result = calculateStockSpan(prices);

        System.out.println("Stock span: " + Arrays.toString(result));
    }
}

/*
Logic:
- Keep indices in a stack.
- Remove previous indices whose prices are less than or equal to today's price.
- The remaining top is the nearest previous day with a higher price.
- Calculate today's span using that index.

Time complexity: O(n)
Space complexity: O(n)
*/
