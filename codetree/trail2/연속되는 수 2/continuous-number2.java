import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        // Please write your code here.

        
        int max = 0;
        int count = 1;
        for(int i = 1; i < arr.length; i++) {
            if(arr[i - 1] != arr[i]) {
                max = Math.max(max, count);
                count = 1;
            }
            else {
                count++;
            }
        }

        max = Math.max(max, count);

        System.out.println(max);
    }
}