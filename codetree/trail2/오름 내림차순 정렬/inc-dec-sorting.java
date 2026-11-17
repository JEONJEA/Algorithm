import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> arr = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            arr.add(sc.nextInt());
        }
        // Please write your code here.

        Collections.sort(arr);
        for(int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();

        Collections.sort(arr, Collections.reverseOrder());
        for(int i : arr) {
            System.out.print(i + " ");
        }
    }
}