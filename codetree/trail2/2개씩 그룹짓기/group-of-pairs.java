import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < 2 * n; i++) {
            list.add(sc.nextInt());
        }
        // Please write your code here.

        Collections.sort(list);
        int max = 0;
        for(int i = 0; i < list.size() / 2; i++) {
            int sum = 0;
            sum += list.get(i) + list.get(list.size() - 1 - i);

            if(max < sum) {
                max = sum;
            }
        }

        System.out.println(max + "");
    }
}