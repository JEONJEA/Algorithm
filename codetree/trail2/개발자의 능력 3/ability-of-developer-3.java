import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] ability = new int[6];

        int ans = 0;
        for (int i = 0; i < 6; i++) {
            ability[i] = sc.nextInt();

            ans += ability[i];
        }
        // Please write your code here.

        int min = 6000000;
        for(int i = 0; i < 4; i++) {
            for(int j = i + 1; j < 5; j++) {
                for(int k = j + 1; k < 6; k++) {
                    int sum = ans - (ability[i] + ability[j] + ability[k]);

                    int n = Math.abs(sum - (ability[i] + ability[j] + ability[k]));

                    min = Math.min(min, n);
                }
            }
        }

        System.out.println(min);
    }
}