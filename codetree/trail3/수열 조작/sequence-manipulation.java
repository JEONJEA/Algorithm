import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.

        LinkedList<Integer> list = new LinkedList<>();
        for(int i = 1; i <= n; i++) {
            list.add(i);
        }

        while(list.size() != 1) {
            list.removeFirst();
            list.add(list.removeFirst());
        }

        System.out.println(list.get(0));

    }
}