import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String A = sc.next();
        // Please write your code here.

        int num1 = 0;
        int num2 = 0;
        int sum = 0;
        for(int i = 1; i < A.length(); i++) {
            char ch = A.charAt(i);

            if(A.charAt(i - 1) == '(' && ch == '(') {
                num1++;
            }

            if(A.charAt(i - 1) == ')' && ch == ')') {
                num2++;
            }

            if(num2 != 0 && (ch == '(' || i == A.length() - 1)) {
                sum = sum + num1 * num2;
                num2 = 0;
            }
        }

        System.out.println(sum);
    }
}