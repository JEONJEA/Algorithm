import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] grid = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
        // Please write your code here.
        int count = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(n - i >= 3 && n - j >= 3) {
                    int num1 = grid[i][j] + grid[i + 1][j] + grid[i + 2][j];
                    int num2 = grid[i][j + 1] + grid[i + 1][j + 1] + grid[i + 2][j + 1];
                    int num3 = grid[i][j + 2] + grid[i + 1][j + 2] + grid[i + 2][j + 2];

                    count = Math.max(count, (num1 + num2 + num3));
                }
            }
        }        

        System.out.println(count);
    }
}