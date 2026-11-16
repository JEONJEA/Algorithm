import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        
        // Please write your code here.

        int count = 1;
        int max = 0;

        for(int i = 1; i < arr.length; i++) {
            if(arr[i - 1] > 0 && arr[i] > 0) {
                count++;
            }
            else if(arr[i - 1] < 0 && arr[i] < 0) {
                count++;
            }
            else {
                max = Math.max(max, count);
                count = 1;
            }
        }

        max = Math.max(max, count);

        System.out.println(max);
    }
}