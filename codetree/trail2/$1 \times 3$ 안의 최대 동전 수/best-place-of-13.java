import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] grid = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();
        // Please write your code here.

        int max = 0;
        for(int i = 0; i < n; i++) {


            for(int j = 1; j < n - 1; j++) {
                int sum = 0;

                int num1 = grid[i][j - 1];
                int num2 = grid[i][j];
                int num3 = grid[i][j + 1];

                sum += num1 + num2 + num3;    
                max = Math.max(max, sum);
            }
        }

        System.out.println(max + "");
    }
}