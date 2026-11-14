import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        for(int i = 0; i < 5; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            String str1 = st.nextToken();
            String str2 = st.nextToken();
            String str3 = st.nextToken();

            String s1 = str1.toUpperCase();
            String s2 = str2.toUpperCase();
            String s3 = str3.toUpperCase();

            bw.write(s1 + " " + s2 + " " + s3 + "\n");
        }


        bw.flush();
        bw.close();
    }
}