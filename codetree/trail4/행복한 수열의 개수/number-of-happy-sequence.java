import java.util.*;
  
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] grid = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();
        
        // Please write your code here.
        if(m == 1) {
            System.out.print(n * 2);
            return;
        }

        int count = 0;

        // 행 먼저
        for(int i = 0; i < n; i++) {
            LinkedList<Integer> list = new LinkedList<>();

            int cnt = 1;
            for(int j = 0; j < n; j++) {
                list.add(grid[i][j]);

                if(j >= 1 && list.get(j - 1) == list.get(j)) {
                    cnt++;
                }
                else if(j >= 1 && list.get(j - 1) != list.get(j)) {
                    cnt = 1;
                }

                if(cnt >= m) {
                    count++;
                    break;
                }
            }
        }

        // 열
        for(int i = 0; i < n; i++) {
            LinkedList<Integer> list = new LinkedList<>();

            int cnt = 1;
            for(int j = 0; j < n; j++) {
                list.add(grid[j][i]);

                if(j >= 1 && list.get(j - 1) == list.get(j)) {
                    cnt++;
                }
                else if(j >= 1 && list.get(j - 1) != list.get(j)) {
                    cnt = 1;
                }   

                if(cnt >= m) {
                    count++;
                    break;
                }
            }
        }

        System.out.println(count);
    }
}