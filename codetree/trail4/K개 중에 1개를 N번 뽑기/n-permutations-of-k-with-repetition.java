import java.util.*;

public class Main {
    public static int k = 0;
    public static int n = 0;
    public static ArrayList<Integer> list = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        k = sc.nextInt();
        n = sc.nextInt();
        // Please write your code here.

        back(1);
    }

    public static void back(int curr) {
        if(curr == n + 1) {
            for(int i : list) {
                System.out.print(i + " ");
            }
            System.out.println();

            return;
        }

        // 1부터 K까지
        
        for(int i = 1; i <= k; i++) {
            list.add(i);
            back(curr + 1);
            list.remove(list.size() - 1);
        }
    }
}