import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        // Please write your code here.

        Stack<Character> stack = new Stack<>();
        stack.push(str.charAt(0));

        boolean flag = true;

        for(int i = 1; i < str.length(); i++) {
            char ch = str.charAt(i);

            if(stack.isEmpty() && ch == ')') {
                flag = false;
                break;
            }
            else if(!stack.isEmpty() && stack.peek() != '(' && ch == ')') {
                flag = false;
                break;
            }
            else if(ch == '(') {
                stack.push(ch);
            }
            else if(!stack.isEmpty() && stack.peek() == '(' && ch == ')') {
                stack.pop();
            }

        }

        if(!stack.isEmpty()) {
            System.out.println("No");
        }
        else if(flag) {
            System.out.println("Yes");
        }
        else {
            System.out.println("No");
        }
    }
}