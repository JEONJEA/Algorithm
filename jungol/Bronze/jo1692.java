package jungol.Bronze;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class jo1692 {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		long num1 = Long.parseLong(br.readLine());
		long num2 = Long.parseLong(br.readLine());
		
		int n1 = (int)num2 % 10;
		int n10 = (int)(num2 % 100) / 10;
		int n100 = (int)num2 / 100;
		
		bw.write(num1 * n1 + "\n");
		bw.write(num1 * n10 + "\n");
		bw.write(num1 * n100 + "\n");
		bw.write(num1 * num2 + "");
		
		
		bw.flush();
		bw.close();
	}
}
