import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String binary = sc.next();
        // Please write your code here.

        int num = 0;
        for(int i = 0; i < binary.length(); i++) {
            char ch = binary.charAt(i);

            num = num * 2 + (ch - '0');
        }

        num *= 17;
        
        LinkedList<Integer> list = new LinkedList<>();
        while(true) {
            if(num < 2) {
                list.addFirst(num);
                break;
            }

            list.addFirst(num % 2);
            num /= 2;
        }

        for(int i : list) {
            System.out.print(i);
        }
    }
}