package jungol.Silver.j1221_후위표기법1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Stack;
import java.util.StringTokenizer;

public class jo1221 {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
//		ArrayList<Integer> list = new ArrayList<>();
		Stack<Integer> stack = new Stack<>();
		
		int m = Integer.parseInt(br.readLine());
		StringTokenizer st = new StringTokenizer(br.readLine());
		for(int i = 0; i < m; i++) {
			char c = st.nextToken().charAt(0);

			if(c == '+') {
				int temp = stack.pop() + stack.pop();
				stack.push(temp);
			}
			else if(c == '-') {
				int temp2 = stack.pop();
				int temp1 = stack.pop();
				stack.push(temp1 - temp2);
			}
			else if(c == '*') {
				int temp = stack.pop() * stack.pop();
				stack.push(temp);
			}
			else if(c == '/') {
				int temp2 = stack.pop();
				int temp1 = stack.pop();
				stack.push(temp1 / temp2);
			}
			else {
				stack.push((int)c - '0');
			}
			
//			if(c == '+') {
//				int fIndex = list.indexOf(3);
//				list.set(i-2, list.get(i-2) + list.get(i-1));
//				list.remove(i-1);
//			}
//			else {
//				list.add((int)c - '0');
//			}
		}
		
		bw.write(stack.pop() + "");
//		bw.write(list.get(0) + "");
		
		bw.flush();
		bw.close();
	}
	

}
