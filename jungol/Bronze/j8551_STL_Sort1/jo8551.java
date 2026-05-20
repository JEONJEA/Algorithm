package jungol.Bronze.j8551_STL_Sort1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.StringTokenizer;

public class jo8551 {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.parseInt(br.readLine());
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		int[] arr = new int[n];
		for(int i = 0; i < n; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}
		
		st = new StringTokenizer(br.readLine());
		int x = Integer.parseInt(st.nextToken());
		int y = Integer.parseInt(st.nextToken());
		
		Arrays.sort(arr, x, y + 1); // 범위 지정 정렬, 마지막은 +1 해야 됨
		
		for(int i = 0; i < n; i++) {
			bw.write(arr[i] + " ");
		}
		
		bw.write("\n");
		
		Arrays.sort(arr);
		for(int i = 0; i < n; i++) {
			bw.write(arr[i] + " ");
		}
		
		bw.flush();
		bw.close();
	}

}
