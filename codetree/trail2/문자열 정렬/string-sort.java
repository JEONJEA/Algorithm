import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        // Please write your code here.

        ArrayList<Character> list = new ArrayList<>();

        for(int i = 0; i < s.length(); i++) {
            list.add(s.charAt(i));
        }

        Collections.sort(list);

        for(char c : list) {
            System.out.print(c);
        }
    }
}