import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m1 = sc.nextInt();
        int d1 = sc.nextInt();
        int m2 = sc.nextInt();
        int d2 = sc.nextInt();
        String A = sc.next();
        // Please write your code here.

        String[] day = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        int[] num_days = {0, 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        int num1 = d1;
        for(int i = 0; i < m1; i++) {
            num1 += num_days[i];
        }

        int num2 = d2;
        for(int i = 0; i < m2; i++) {
            num2 += num_days[i];
        }
        
        int idx = 0;
        for(int i = 0; i < day.length; i++) {
            if(day[i].equals(A)) {
                idx = i;
            }
        }

        int num = num2 - num1 - idx;

        if(num < 0) {
            System.out.println(0);
        }
        else {
            System.out.println(num / 7 + 1);
        }
        
    }
}