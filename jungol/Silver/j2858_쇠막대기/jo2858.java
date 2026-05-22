package jungol.Silver.j2858_쇠막대기;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Stack;

public class jo2858 {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		Stack<Character> stack = new Stack<>();
		int result = 0;
		
		String str = br.readLine();
		for(int i = 0; i < str.length(); i++) {
			if(str.charAt(i) == '(') {
				stack.push(str.charAt(i));
			}
			else if(str.charAt(i) == ')'){
				stack.pop();
				
				if(str.charAt(i - 1) == '(') {
					result += stack.size();
				}
				else if(str.charAt(i - 1) == ')') {
					result++;
				}
			}
		}
		
		bw.write(result + "");
		
		bw.flush();
		bw.close();
	}

}
