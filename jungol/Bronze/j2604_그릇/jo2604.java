package jungol.Bronze.j2604_그릇;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class jo2604 {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		String str = br.readLine();
		
		int sum = 10;
		for(int i = 1; i < str.length(); i++) {
			char ch = str.charAt(i);
			
			if(ch == str.charAt(i - 1)) {
				sum += 5;
			}
			else {
				sum += 10;
			}
		}
		
		bw.write(sum + "");
		
		bw.flush();
		bw.close();
	}

}
