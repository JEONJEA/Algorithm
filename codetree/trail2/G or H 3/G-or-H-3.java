import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        Map<Integer, Character> map = new HashMap<>();
        int maxNum = 0;
        for (int i = 0; i < n; i++) {
            int pos = sc.nextInt();
            char c = sc.next().charAt(0);

            map.put(pos, c);
            maxNum = Math.max(maxNum, pos);
        }
        // Please write your code here.

        // 배열에 값 넣기
        int[] arr = new int[10001];
        for(int key : map.keySet()) {
            if(map.get(key) == 'G') {
                arr[key - 1] = 1;
            }
            else if(map.get(key) == 'H') {
                arr[key - 1] = 2;
            }
        }

        int max = 0;

        if(maxNum <= k) {
            int sum = 0;
            for(int i : arr) {
                sum += i;
            }

            System.out.println(sum);
            return;
        }

        for(int i = 0; i <= maxNum; i++) {

            int sum = 0;
            for(int j = i; j <= k + i; j++) {
                if(j < 10001) {
                    sum += arr[j];
                }
            }

            max = Math.max(max, sum);
        }

        System.out.println(max);
    }
}