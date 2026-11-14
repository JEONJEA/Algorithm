import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int[][] arr = new int[2][4];

        double sum = 0;
        for(int i = 0; i < 2; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
            arr[i][2] = Integer.parseInt(st.nextToken());
            arr[i][3] = Integer.parseInt(st.nextToken());

            double garo = arr[i][0] + arr[i][1] + arr[i][2] + arr[i][3];
            System.out.printf("%.1f ", garo / 4);

            sum += arr[i][0] + arr[i][1] + arr[i][2] + arr[i][3];
        }

        System.out.println();

        for(int i = 0; i < 4; i++) {
            double sero = arr[0][i] + arr[1][i];

            System.out.printf("%.1f ", sero / 2);
        }

        System.out.println();
        System.out.printf("%.1f", sum / 8);

        bw.flush();
        bw.close();
    }
}