package jungol.Bronze.j1658_최대공약수와최소공배수;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class jo1658 {

	public static void main(String[] args) throws IOException  {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	
		StringTokenizer st = new StringTokenizer(br.readLine());
		int num1 = Integer.parseInt(st.nextToken());
		int num2 = Integer.parseInt(st.nextToken());
		
		int gcd = gcd(num1, num2);
		bw.write(gcd + "\n");
		bw.write(num1 * num2 / gcd + "");
		
		bw.flush();
		bw.close();
	}
	
	// 최대공약수
	public static int gcd(int num1, int num2) {
		if(num2 == 0) {
			return num1;
		}
		else {
			return gcd(num2, num1 % num2);
		}
	}

}
