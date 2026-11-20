import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.

        recursion_sort(n);
        System.out.println();
        recursion_reverse_sort(n);
    }

    public static void recursion_sort(int n) {
        if(n == 0) return;

        recursion_sort(n - 1);
        System.out.print(n + " ");
    }

    public static void recursion_reverse_sort(int n) {
        if(n == 0) return;

        System.out.print(n + " ");
        recursion_reverse_sort(n - 1);
    }
}