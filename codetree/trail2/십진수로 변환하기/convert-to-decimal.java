import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String binary = sc.next();
        // Please write your code here.

        int num = 0;

        for(int i = 0; i < binary.length(); i++) {
            char ch = binary.charAt(i);

            num = num * 2 + (ch - '0');
        }

        System.out.println(num);
    }
}