import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> a = new ArrayList<>();
        ArrayList<Integer> b = new ArrayList<>();
    
        for (int i = 0; i < n; i++) {
            a.add(sc.nextInt());
        }
        for (int i = 0; i < n; i++) {
            b.add(sc.nextInt());
        }
        // Please write your code here.

        Collections.sort(a);
        Collections.sort(b);
        boolean flag = false;
        for(int i = 0; i < a.size(); i++) {
            if(a.get(i) != b.get(i)) {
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