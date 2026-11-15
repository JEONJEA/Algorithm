import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();
        // Please write your code here.

        int num = 0;
        int count = 0;
        for(int i = 0; i < a.length(); i++) {
            char ch = a.charAt(i);

            if(ch - '0' == 0 && count == 0) {
                ch = '1';
                count = 1;
            }
            else if(i == a.length() - 1 && count == 0) {
                ch = '0';
                count = 1;
            }
            num = num * 2 + (ch - '0');
        }

        System.out.println(num);
    }
}