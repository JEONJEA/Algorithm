import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sCode = sc.next();
        char mPoint = sc.next().charAt(0);
        int time = sc.nextInt();
        // Please write your code here.

        Meeting mt = new Meeting(sCode, mPoint, time);

        System.out.println("secret code : " + mt.sCode);
        System.out.println("meeting point : " + mt.mPoint);
        System.out.println("time : " + mt.time);
        
    }

}
class Meeting {
        String sCode;
        char mPoint;
        int time;

        Meeting(String sCode, char mPoint, int time) {
            this.sCode = sCode;
            this.mPoint = mPoint;
            this.time = time;
        }
}

