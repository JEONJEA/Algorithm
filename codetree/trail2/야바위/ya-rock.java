import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        int[] c = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            b[i] = sc.nextInt();
            c[i] = sc.nextInt();
        }
        // Please write your code here.

        int max = 0;

        for(int i = 0; i < 3; i++) {
            // 조약돌 위치
            int shingle = i + 1;

            int count = 0;
            for(int j = 0; j < n; j++) {
                // 조약돌 위치 바꾸기
                if(shingle == a[j]) {
                    shingle = b[j];
                }
                else if(shingle == b[j]) {
                    shingle = a[j];
                }

                if(shingle == c[j]) {
                    count++;
                }
            }
            max = Math.max(max, count);
        }

        System.out.println(max);
    }
}