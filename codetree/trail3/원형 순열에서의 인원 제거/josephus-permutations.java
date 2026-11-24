import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        // Please write your code here.

        LinkedList<Integer> ans = new LinkedList<>();

        LinkedList<Integer> list = new LinkedList<>();
        for(int i = 1; i <= n; i++) {
            list.add(i);
        }

        int idx = k - 1;
        while(list.size() > 0) {
            idx %= list.size();
            ans.add(list.remove(idx));

            idx += (k - 1);
        }

        for(int i : ans) {
            System.out.print(i + " ");
        }
    }
}