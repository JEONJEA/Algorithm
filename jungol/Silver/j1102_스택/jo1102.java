package jungol.Silver.j1102_스택;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Stack;
import java.util.StringTokenizer;

public class jo1102 {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

		Stack<Integer> stack = new Stack<>();

		int n = Integer.parseInt(br.readLine());
		for (int i = 0; i < n; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			char c = st.nextToken().charAt(0);

			if (c == 'i') {
				int num = Integer.parseInt(st.nextToken());

				stack.push(num);
			} 
			else if (c == 'c') {
				bw.write(stack.size() + "\n");
			} 
			else if (c == 'o') {
				if (stack.isEmpty()) {
					bw.write("empty\n");
				} 
				else {
					bw.write(stack.pop() + "\n");
				}
			}
		}

		bw.flush();
		bw.close();
	}

}
