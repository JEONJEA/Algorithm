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

        // 1월 1일부터 날짜 세기
        int num1 = d1;
        for(int i = 1; i < m1; i++) {
            num1 += num_days[i];
        }

        int num2 = d2;
        for(int i = 1; i < m2; i++) {
            num2 += num_days[i];
        }

        if(num1 > num2) {
            System.out.println(day[(7 - (num1 - num2) % 7) % 7]);
        }
        else {
            System.out.println(day[(num2 - num1) % 7]);
        }
        
        

    }
}