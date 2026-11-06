import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int c = sc.nextInt();
        int g = sc.nextInt();
        int h = sc.nextInt();
        int[] ta = new int[n];
        int[] tb = new int[n];
        for (int i = 0; i < n; i++) {
            ta[i] = sc.nextInt();
            tb[i] = sc.nextInt();
        }
        // Please write your code here.

        // 온도 찾기
        int maxOn = 0;
        int minOn = 10000000;
        for(int i = 0; i < ta.length; i++) {
            if(maxOn < ta[i]) {
                maxOn = ta[i];
            }
            if(minOn > ta[i]) {
                minOn = ta[i];
            }
        }
        for(int i = 0; i < tb.length; i++) {
            if(maxOn < tb[i]) {
                maxOn = tb[i];
            }
            if(minOn > tb[i]) {
                minOn = tb[i];
            }
        }

        // 범위 사이 = g, 범위 초과 = h, 범위 미만 = c
        int max = 0;
        for(int i = minOn - 1; i <= maxOn + 1; i++) {
            int sum = 0;

            for(int j = 0; j <  ta.length; j++) {    
                if(ta[j] > i) {
                    sum += c;    
                }
                else if(ta[j] <= i && tb[j] >= i) {
                    sum += g;
                }
                else if(tb[j] < i) {
                    sum += h;
                }
            }

            max = Math.max(max, sum);
        }

        System.out.println(max + "");
    }
}