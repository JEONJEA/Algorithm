package jungol.Silver.j1687_큐;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class jo1687 {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		Queue<Integer> q = new LinkedList<>();
		
		int n = Integer.parseInt(br.readLine());
		for(int i = 0; i < n; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			char c = st.nextToken().charAt(0);
			if(c == 'i') {
				int num = Integer.parseInt(st.nextToken());
				
				q.offer(num);
			}
			else if(c == 'o') {
				if(q.isEmpty()) {
					bw.write("empty\n");
				}
				else {
					bw.write(q.poll() + "\n");
				}
			}
			else if(c == 'c') {
				bw.write(q.size() + "\n");
			}
			
		}
		
		bw.flush();
		bw.close();
	}

}
