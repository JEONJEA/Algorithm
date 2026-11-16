import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        int[] arr = new int[201];

        for (int i = 0; i < n; i++) {
            int num1 = sc.nextInt() + 100;
            int num2 = sc.nextInt() + 100;

            for(int j = num1; j < num2; j++) {
                arr[j]++;
            }
        }
        // Please write your code here.

        int max = 0;
        for(int i = 0; i < 201; i++) {
            if(max < arr[i]) {
                max = arr[i];
            }
        }

        System.out.println(max);

    }
}