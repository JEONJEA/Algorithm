import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x = new int[n];
        int[] y = new int[n];
        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
            y[i] = sc.nextInt();
        }
        // Please write your code here.

        int min = Integer.MAX_VALUE;

        for(int i = 0; i < n - 1; i++) {
            for(int j = i + 1; j < n; j++) {
                int num1 = (x[i] - x[j]) * (x[i] - x[j]);
                int num2 = (y[i] - y[j]) * (y[i] - y[j]);

                min = Math.min(min, num1 + num2);
            }
        }

        System.out.println(min);
    }
}