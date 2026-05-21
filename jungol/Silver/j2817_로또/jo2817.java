package jungol.Silver.j2817_로또;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class jo2817 {
	
	static int[] arr; // 입력받은 숫자들 저장
	static int[] result = new int[6]; // 로또 6개 저장
	static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		int k = Integer.parseInt(st.nextToken());
		arr = new int[k];
		for(int i = 0; i < k; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}
		
		recursion(0, 0);
		
		bw.flush();
		bw.close();
	}
	
	public static void recursion(int depth, int startIndex) throws Exception {
		// 로또 번호 6개가 다 채워졌다면 출력
		if(depth == 6) {
			for(int i = 0; i < 6; i++) {
				bw.write(result[i] + " ");
			}
			bw.write("\n");

			return;
		}
		
		
		for(int i = startIndex; i < arr.length; i++) {
			result[depth] = arr[i];
			
			recursion(depth + 1, i + 1);
		}
		
	}

}
