import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.

        LinkedList<Integer> list = new LinkedList<>();
        while(true) {
            if(n < 2) {
                list.addFirst(n);
                break;
            }

            list.addFirst(n % 2);
            n /= 2;
        }

        for(int i : list) {
            System.out.print(i);
        }
    }
}