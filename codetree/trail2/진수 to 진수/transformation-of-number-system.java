import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        String N = sc.next();
        // Please write your code here.

        int num = 0;
        for(int i = 0; i < N.length(); i++) {
            char ch = N.charAt(i);

            num = num * A + (ch - '0');
        }

        LinkedList<Integer> list = new LinkedList<>();
        while(true) {
            if(num < B) {
                list.addFirst(num);
                break;
            }

            list.addFirst(num % B);
            num /= B;
        }

        for(int i : list) {
            System.out.print(i);
        }
    }
}