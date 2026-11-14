import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();
        // Please write your code here.

        int num11 = 11 + (11 * 60) + (11 * 60 * 24);

        int number = C + (B * 60) + (A * 60 * 24);

        if(number < num11) {
            System.out.println("-1");
        }
        else {
            System.out.println(number - num11);
        }
    }
}