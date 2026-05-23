package jungol.Bronze.j3135_구간의합구하기;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class jo3135 {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.parseInt(br.readLine());
		StringTokenizer st = new StringTokenizer(br.readLine());
		// arr[0] = 0으로 설정하기 위해 크기 + 1
		long[] arr = new long[n + 1];
		
		// 누적합
		for(int i = 1; i <= n; i++) {
			arr[0] = 0;
			int num = Integer.parseInt(st.nextToken());
			arr[i] =  arr[i - 1] + num;
		}
		
//		for(int i = 1; i <= n; i++) {
//			bw.write(arr[i] + " ");
//		}
		
		int q = Integer.parseInt(br.readLine());
		for(int i = 1; i <= q; i++) {
			long result = 0;
			
			st = new StringTokenizer(br.readLine());
			
			int num1 = Integer.parseInt(st.nextToken());
			int num2 = Integer.parseInt(st.nextToken());
			
			
			result += (arr[num2] - arr[num1 - 1]);
			
			bw.write(result + "\n");
		}
		
		bw.flush();
		bw.close();
	}

}
