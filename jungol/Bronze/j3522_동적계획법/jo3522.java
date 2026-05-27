package jungol.Bronze.j3522_동적계획법;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;

public class jo3522 {

	static ArrayList<Integer> arr = new ArrayList<>();
	static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	
	public static void main(String[] args) throws Exception  {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		bw.write(1134903170 % 1000000007 + "\n");
		
		arr.add(1);
		arr.add(1);
		
		int n = Integer.parseInt(br.readLine());
		fibo(n - 1);
		
		bw.flush();
		bw.close();
	}
	
	static void fibo(int n) throws Exception {
		if(n == 0 || n == 1) {
			bw.write("1");
		}
		else {
			for(int i = 2; i <= n; i++) {
				int num1 = arr.get(i - 2);
				int num2 = arr.get(i - 1);
				
				int result = (num1 + num2) % 1000000007;
				arr.add(result);
			}
			
			bw.write(arr.get(n) + "");
		}
		
		
		
		
	}

}
