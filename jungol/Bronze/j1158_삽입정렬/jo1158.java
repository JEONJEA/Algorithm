package jungol.Bronze.j1158_삽입정렬;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.StringTokenizer;

public class jo1158 {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.parseInt(br.readLine());
		StringTokenizer st = new StringTokenizer(br.readLine());
		int[] arr = new int[n];
		for(int i = 0; i < n; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}
		int j = 1;
		for(int i = 0; i < n - 1; i++) {
			
			Arrays.sort(arr, 0, j + 1);
			
			for(int k = 0; k < n; k++) {
				bw.write(arr[k] + " ");
			}
			bw.write("\n");
			j++;
		}
		
		bw.flush();
		bw.close();
	}

}
