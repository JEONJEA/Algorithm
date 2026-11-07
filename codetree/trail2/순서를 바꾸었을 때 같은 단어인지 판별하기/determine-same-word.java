import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word1 = sc.next();
        String word2 = sc.next();
        // Please write your code here.

        ArrayList<Character> list1 = new ArrayList<>();
        ArrayList<Character> list2 = new ArrayList<>();
        for(int i = 0; i < word1.length(); i++) {
            char ch1 = word1.charAt(i);

            list1.add(ch1);
        }
        for(int i = 0; i < word2.length(); i++) {
            char ch2 = word2.charAt(i);

            list2.add(ch2);
        }

        Collections.sort(list1);
        Collections.sort(list2);

        boolean flag = false;
        for(int i = 0; i < list1.size(); i++) {
            if(list1.size() != list2.size()) {
                flag = false;
                break;
            }
            else if(list1.get(i) != list2.get(i)) {
                flag = false;
                break;
            }
            else {
                flag = true;
            }
        }

        if(flag) {
            System.out.println("Yes");
        }
        else {
            System.out.println("No");
        }
    }
}
