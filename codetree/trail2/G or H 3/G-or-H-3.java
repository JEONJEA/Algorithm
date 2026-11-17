import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] arr = new int[10001];

        int maxNum = 0;
        for (int i = 0; i < n; i++) {
            int pos = sc.nextInt();
            char c = sc.next().charAt(0);

            if(c == 'G') {
                arr[pos] = 1;
            }
            else if(c == 'H') {
                arr[pos] = 2;
            }

            maxNum = Math.max(maxNum, pos);
        }
        // Please write your code here.

        int max = 0;
        int sum = 0;
        for(int i = 1; i <= maxNum; i++) {
            sum += arr[i];

            if(i > k + 1) {
                sum -= arr[i - (k + 1)];
            }

            max = Math.max(max, sum);
        }

        System.out.println(max);
    }
}