import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String id = sc.next();
        int level = sc.nextInt();
        // Please write your code here.

        User user = new User("codetree", 10);

        System.out.println("user " + user.id + " lv " + user.level);

        user.id = id;
        user.level = level;
        System.out.println("user " + user.id + " lv " + user.level);

    }
}
class User {
    String id;
    int level;

    User(String id, int level) {
        this.id = id;
        this.level = level;
    }
}