import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        // Please write your code here.

        int max = 0;
        for(int i = x; i <= y; i++) {
            int num10000 = i / 10000;
            int num1000 = i / 1000 % 10;
            int num100 = i / 100 % 10;
            int num10 = i / 10 % 10;
            int num1 = i % 10;

            int sum = num10000 + num1000 + num100 + num10 + num1;
            max = Math.max(max, sum);
        }

        System.out.println(max);
    }
}