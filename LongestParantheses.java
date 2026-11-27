import java.util.Scanner;
import java.util.Stack;

public class LongestParantheses {

    public static int longestValidParentheses(String s) {

        Stack<Integer> stack = new Stack<>();
        stack.push(-1);

        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == '(') {
                stack.push(i);
            } else {
                stack.pop();

                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    int length = i - stack.peek();
                    maxLength = Math.max(maxLength, length);
                }
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {

        System.out.println("Write a string");
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int result = longestValidParentheses(s);

        System.out.println(result);

        sc.close();
    }
}