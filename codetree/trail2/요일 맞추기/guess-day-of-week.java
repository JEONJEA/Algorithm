import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m1 = sc.nextInt();
        int d1 = sc.nextInt();
        int m2 = sc.nextInt();
        int d2 = sc.nextInt();
        // Please write your code here.

        String[] day = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        int[] num_days = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        int num = 0;
        if(m1 > m2) {
            for(int i = m2; i < m1; i++) {
                num += num_days[i];
            }
            num = num - d2 + d1;
            num %= 7;

            System.out.println(day[(7 - num) % 7]);
        }
        else if(m1 < m2) {
            for(int i = m1; i < m2; i++) {
                num += num_days[i];
            }
            num = num - d1 + d2;
            num %= 7;

            System.out.println(day[(num + 7) % 7]);
        }
        else {
            if(d1 > d2) {
                num = d1 - d2;
                num %= 7;
                
                System.out.println(day[(7 - num) % 7]);
            }
            else {
                num = d2 - d1;
                num %= 7;

                System.out.println(day[(0 + num) % 7]);
            }
        }
    }
}