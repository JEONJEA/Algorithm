import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int n = Integer.parseInt(br.readLine());
        // Please write your code here.

        LinkedList<Integer> list = new LinkedList<>();
        // StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            String str = st.nextToken();
            if(str.equals("push")) {
                int num = Integer.parseInt(st.nextToken());
                list.add(num);
            }
            else if(list.size() != 0 && str.equals("pop")) {
                int number = list.poll();
                bw.write(number + "\n");
            }
            else if(str.equals("size")) {
                bw.write(list.size() + "\n");
            }
            else if(str.equals("empty")) {
                if(list.size() == 0) {
                    bw.write("1\n");
                }
                else {
                    bw.write("0\n");
                }
            }
            else if(list.size() != 0 && str.equals("front")) {
                bw.write(list.get(0) + "\n");
            }

            
        }

        bw.flush();
        bw.close();
    }
}