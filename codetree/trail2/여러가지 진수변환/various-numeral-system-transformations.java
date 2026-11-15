import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int b = sc.nextInt();
        // Please write your code here.

        LinkedList<Integer> list = new LinkedList<>();
        
        while(true) {
            if(n < b) {
                list.addFirst(n);
                break;
            }

            list.addFirst(n % b);
            n /= b;
        }

        for(int i : list) {
            System.out.print(i);
        }
    }
}