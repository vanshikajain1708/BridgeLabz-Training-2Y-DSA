import java.util.*;

public class StockSpan {

    static void calculateSpan(int price[], int n) {
        Stack<Integer> stack = new Stack<>();
        int span[] = new int[n];

        stack.push(0);
        span[0] = 1;

        for (int i = 1; i < n; i++) {

            while (!stack.isEmpty() && price[stack.peek()] <= price[i]) {
                stack.pop();
            }

            span[i] = stack.isEmpty() ? (i + 1) : (i - stack.peek());

            stack.push(i);
        }

        System.out.println(Arrays.toString(span));
    }

    public static void main(String[] args) {
        int price[] = {100, 80, 60, 70, 60, 75, 85};
        calculateSpan(price, price.length);
    }
}