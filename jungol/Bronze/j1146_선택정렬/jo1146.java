package jungol.Bronze.j1146_선택정렬;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class jo1146 {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.parseInt(br.readLine());
		StringTokenizer st = new StringTokenizer(br.readLine());
		int[] arr = new int[n];
		for(int i = 0; i < n; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}
		
		for(int i = 0; i < n - 1; i++) {
			int min = 101;
			int minIndex = n - 1;
			for(int j = i; j < n; j++) {
				if(min > arr[j]) {
					min = arr[j];
					minIndex = j;
				}
			}
			int temp = arr[i];
			arr[i] = min;
			arr[minIndex] = temp;
			
			for(int k = 0; k < n; k++) {
				bw.write(arr[k] + " ");
			}
			bw.write("\n");
		}
		
		bw.flush();
		bw.close();
	}

}
