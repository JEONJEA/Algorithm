import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        // Please write your code here.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int count = 0;

        ArrayList<String> list = new ArrayList<>();

        int idx = 1;
        while(true) {
            String str = br.readLine();

            if(str.equals("0")) break;

            if(idx % 2 == 1) {
                list.add(str);
            }

            idx++;
            count++;
        }

        bw.write(count + "\n");
        for(String st : list) {
            bw.write(st + "\n");
        }

        bw.flush();
        bw.close();
    }
}