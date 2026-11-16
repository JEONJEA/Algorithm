import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        int[] arr = new int[103];
        for (int i = 0; i < n; i++) {
            int num1 = sc.nextInt();
            int num2 = sc.nextInt();

            for(int j = num1; j <= num2; j++) {
                arr[j]++;
            }
        }
        // Please write your code here.

        int max = 0;
        for(int i = 0; i < 103; i++) {
            if(max < arr[i]) {
                max = arr[i];
            }
        }

        System.out.println(max);
    }
}