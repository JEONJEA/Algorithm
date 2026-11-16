import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int[] arr = new int[2001];
        int idx = 1000;
        for (int i = 0; i < N; i++) {
            int x = sc.nextInt() + 1000;
            char dir = sc.next().charAt(0);
            // Please write your code here.

            for(int j = 1000; j < x; j++) {
                if(dir == 'R') {
                    arr[idx++]++;
                }
                else if(dir == 'L') {
                    arr[--idx]++;
                }
            }
        }

        int ans = 0;
        for(int i = 0; i < 2001; i++) {
            if(arr[i] >= 2) {
                ans++;
            }
        }

        System.out.println(ans);
    }
}