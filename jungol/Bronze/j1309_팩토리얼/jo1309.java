package jungol.Bronze.j1309_팩토리얼;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class jo1309 {
	
	static long sum = 1;

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.parseInt(br.readLine());
		fact(n);
		bw.write(sum + "");
		
		bw.flush();
		bw.close();
	}
	
	public static void fact(int n) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		if(n <= 1) {
			bw.write("1! = 1\n");
			bw.flush();
		}
		else {
			bw.write(n + "! = " + n + " * " + (n - 1) + "!\n");
			bw.flush();
			fact(n - 1);
			sum *= n;
		}
	}

}
